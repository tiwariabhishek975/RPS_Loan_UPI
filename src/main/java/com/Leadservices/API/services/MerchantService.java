package com.Leadservices.API.services;

import com.Leadservices.API.dto.MerchantDto;
import com.Leadservices.API.entity.Merchant;
import com.Leadservices.API.entity.Wallet;
import com.Leadservices.API.exceptions.ResourceNotFoundException;
import com.Leadservices.API.exceptions.ValidationException;
import com.Leadservices.API.repository.MerchantRepository;
import com.Leadservices.API.repository.WalletRepository;




import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

import javax.transaction.Transactional;

@Service
@RequiredArgsConstructor
public class MerchantService {
    
    private final MerchantRepository merchantRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Merchant createMerchant(MerchantDto dto) {
        if (merchantRepository.existsByEmail(dto.getEmail())) {
            throw new ValidationException("Email already registered");
        }

        Merchant merchant = new Merchant();
        merchant.setName(dto.getName());
        merchant.setContactNumber(dto.getContactNumber());
        merchant.setEmail(dto.getEmail());
        merchant.setBusinessType(dto.getBusinessType());
        merchant.setAddress(dto.getAddress());
        merchant.setPassword(passwordEncoder.encode(dto.getPassword()));

        Merchant savedMerchant = merchantRepository.save(merchant);

        // Create wallet
        Wallet wallet = new Wallet();
        wallet.setMerchant(savedMerchant);
        wallet.setBalance(BigDecimal.ZERO);
        walletRepository.save(wallet);

        return savedMerchant;
    }

    public Merchant getMerchantById(Long id) {
        return merchantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Merchant not found"));
    }
    
    // New method to get all merchant IDs
    public List<Long> getAllMerchantIds() {
        return merchantRepository.findAllMerchantIds();
    }
}