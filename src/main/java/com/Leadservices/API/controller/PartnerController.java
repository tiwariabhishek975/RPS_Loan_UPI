package com.Leadservices.API.controller;

import com.Leadservices.API.dto.PartnerDto;
import com.Leadservices.API.entity.Partner;
import com.Leadservices.API.services.PartnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@RequiredArgsConstructor
public class PartnerController {
    private final PartnerService partnerService;

    @PostMapping
    public ResponseEntity<Partner> createPartner(@RequestBody PartnerDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(partnerService.createPartner(dto));
    }

    @GetMapping
    public ResponseEntity<List<Partner>> getAllPartners() {
        return ResponseEntity.ok(partnerService.getAllPartners());
    }

    @GetMapping("/ids")
    public ResponseEntity<List<Long>> getAllPartnerIds() {
        return ResponseEntity.ok(partnerService.getAllPartnerIds());
    }
}