package com.Leadservices.API.controller;

import com.Leadservices.API.dto.WalletBalanceResponse;
import com.Leadservices.API.services.WalletService;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/wallets")
@RequiredArgsConstructor
public class WalletController {
    
    private final WalletService walletService;
    
    @GetMapping("/{merchantId}/balance")
    public ResponseEntity<WalletBalanceResponse> getWalletBalance(
            @PathVariable Long merchantId
    ) {
        BigDecimal balance = walletService.getBalanceByMerchantId(merchantId);
        return ResponseEntity.ok(new WalletBalanceResponse(balance));
    }
    
    @GetMapping("/ids")
    public ResponseEntity<List<Long>> getAllWalletIds() {
        List<Long> walletIds = walletService.getAllWalletIds();
        return ResponseEntity.ok(walletIds);
    }
}