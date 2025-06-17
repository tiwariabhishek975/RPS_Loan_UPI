package com.Leadservices.API.controller;

import com.Leadservices.API.dto.CollectionRequest;
import com.Leadservices.API.dto.CollectionResponse;
import com.Leadservices.API.dto.OTPVerificationRequest;
import com.Leadservices.API.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
public class CollectionController {
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<CollectionResponse> initiateCollection(@RequestBody CollectionRequest request) {
        return ResponseEntity.ok(transactionService.initiateCollection(request));
    }

    @PostMapping("/{transactionId}/verify-otp")
    public ResponseEntity<CollectionResponse> verifyOTP(
        @PathVariable Long transactionId, 
        @RequestBody OTPVerificationRequest request
    ) {
        request.setTransactionId(transactionId);
        return ResponseEntity.ok(transactionService.verifyOTP(request));
    }
}