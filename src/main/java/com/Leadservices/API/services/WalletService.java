package com.Leadservices.API.services;

import com.Leadservices.API.entity.Wallet;
import com.Leadservices.API.exceptions.ResourceNotFoundException;
import com.Leadservices.API.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WalletService {
    
    private final WalletRepository walletRepository;
    
    public BigDecimal getBalanceByMerchantId(Long merchantId) {
        return walletRepository.findByMerchantId(merchantId)
                .map(Wallet::getBalance)
                .orElseThrow(() -> new ResourceNotFoundException("Wallet not found for merchant"));
    }
    
    public List<Long> getAllWalletIds() {
        return walletRepository.findAll()
                .stream()
                .map(Wallet::getId)
                .collect(Collectors.toList());
    }
}