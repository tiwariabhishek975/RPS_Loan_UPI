package com.Leadservices.API.controller;

import com.Leadservices.API.dto.MerchantDto;
import com.Leadservices.API.entity.Merchant;
import com.Leadservices.API.services.MerchantService;
import lombok.RequiredArgsConstructor;



import javax.validation.Valid;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/merchants")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @PostMapping
    public ResponseEntity<Merchant> createMerchant(@Valid @RequestBody MerchantDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(merchantService.createMerchant(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Merchant> getMerchant(@PathVariable Long id) {
        return ResponseEntity.ok(merchantService.getMerchantById(id));
    }

    // New GET API to fetch all merchant IDs
    @GetMapping("/ids")
    public ResponseEntity<List<Long>> getAllMerchantIds() {
        List<Long> merchantIds = merchantService.getAllMerchantIds();
        return ResponseEntity.ok(merchantIds);
    }
}