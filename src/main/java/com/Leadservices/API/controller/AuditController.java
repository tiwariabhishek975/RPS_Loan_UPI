package com.Leadservices.API.controller;

import com.Leadservices.API.dto.AuditLogDto;
import com.Leadservices.API.entity.AuditLog;
import com.Leadservices.API.services.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {
    private final AuditService auditService;

    @PostMapping
    public void logAudit(@RequestBody AuditLogDto dto) {
        auditService.logAction(dto.getAction(), dto.getPerformedBy(), dto.getTransactionId());
    }
}
