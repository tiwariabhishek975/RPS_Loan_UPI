package com.Leadservices.API.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.Leadservices.API.dto.TransactionFilterResponse;
import com.Leadservices.API.entity.Transaction;
import com.Leadservices.API.repository.TransactionRepository;

import com.Leadservices.API.dto.CollectionRequest;
import com.Leadservices.API.dto.CollectionResponse;
import com.Leadservices.API.dto.OTPVerificationRequest;
import com.Leadservices.API.entity.*;
import com.Leadservices.API.exceptions.InsufficientBalanceException;
import com.Leadservices.API.exceptions.InvalidOTPException;
import com.Leadservices.API.repository.*;
import com.Leadservices.API.utility.OTPGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final MerchantRepository merchantRepository;
    private final PartnerRepository partnerRepository;
    private final EmployeeRepository employeeRepository;
    private final WalletRepository walletRepository;
    private final NotificationService notificationService;
    
    public Page<TransactionFilterResponse> getFilteredTransactions(Date fromDate, Date toDate, String kamId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Transaction> transactions = transactionRepository.findFilteredTransactions(fromDate, toDate, kamId, pageable);
        return transactions.map(transaction -> new TransactionFilterResponse(
                transaction.getTransactionId(),
                transaction.getUserMasterEntity().getUserid(),
                transaction.getUserMasterEntity().getUserName(),
                transaction.getUserMasterEntity().getUserType(),
                transaction.getTranAmount(),
                transaction.getTranStatus(),
                transaction.getTranType(),
                transaction.getTransactionOn(),
                transaction.getBcAgentId()
        ));
    }
    
    // CMS METHODS
    @Transactional
    public CollectionResponse initiateCollection(CollectionRequest request) {
        Merchant merchant = merchantRepository.findById(request.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found"));
        
        Partner partner = partnerRepository.findById(request.getPartnerId())
                .orElseThrow(() -> new RuntimeException("Partner not found"));
        
        Optional<Employee> employee = employeeRepository.findByContactNumber(request.getEmployeeMobile());
        
        Wallet wallet = walletRepository.findByMerchantId(request.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
        
        // Convert BigDecimal to Double for comparison
        if(wallet.getBalance().doubleValue() < request.getTranAmount()) {
            throw new InsufficientBalanceException("Insufficient wallet balance");
        }
        
        String otp = OTPGenerator.generateOTP();
        Transaction transaction = new Transaction();
        transaction.setMerchant(merchant);
        transaction.setPartner(partner);
        transaction.setEmployee(employee.orElse(null));
        transaction.setTranAmount(request.getTranAmount());
        transaction.setRemarks(request.getRemarks());
        transaction.setStatus("PENDING_OTP");
        transaction.setOtp(otp);
        transaction.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
        transaction.setCreatedAt(LocalDateTime.now());
        
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        // Send OTP to employee
        employee.ifPresent(emp -> 
            notificationService.sendOTP(emp.getContactNumber(), otp)
        );
        
        // Convert to response DTO
        return convertToCollectionResponse(savedTransaction);
    }
    
    @Transactional
    public CollectionResponse verifyOTP(OTPVerificationRequest request) {
        Transaction transaction = transactionRepository.findByTransactionId(request.getTransactionId())
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        
        if(!transaction.getOtp().equals(request.getOtp())) {
            throw new InvalidOTPException("Invalid OTP");
        }
        
        if(LocalDateTime.now().isAfter(transaction.getOtpExpiry())) {
            throw new InvalidOTPException("OTP expired");
        }
        
        Wallet wallet = walletRepository.findByMerchantId(transaction.getMerchant().getId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
        
        // Convert BigDecimal to Double, perform subtraction, then convert back to BigDecimal
        Double currentBalance = wallet.getBalance().doubleValue();
        Double newBalance = currentBalance - transaction.getTranAmount();
        wallet.setBalance(BigDecimal.valueOf(newBalance));
        walletRepository.save(wallet);
        
        transaction.setStatus("COMPLETED");
        Transaction savedTransaction = transactionRepository.save(transaction);
        
        // Convert to response DTO
        return convertToCollectionResponse(savedTransaction);
    }
    
    // Helper method to convert Transaction entity to CollectionResponse DTO
    private CollectionResponse convertToCollectionResponse(Transaction transaction) {
        CollectionResponse response = new CollectionResponse();
        response.setTransactionId(transaction.getTransactionId());
        response.setTranAmount(transaction.getTranAmount());
        response.setMerchant(transaction.getMerchant());
        response.setPartner(transaction.getPartner());
        response.setEmployee(transaction.getEmployee());
        response.setRemarks(transaction.getRemarks());
        response.setStatus(transaction.getStatus());
        response.setOtp(transaction.getOtp());
        response.setOtpExpiry(transaction.getOtpExpiry());
        response.setCreatedAt(transaction.getCreatedAt());
        return response;
    }
}