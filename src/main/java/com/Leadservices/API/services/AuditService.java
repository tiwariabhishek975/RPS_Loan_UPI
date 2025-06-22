package com.Leadservices.API.services;

import com.Leadservices.API.entity.AuditLog;
import com.Leadservices.API.entity.Transaction;
import com.Leadservices.API.repository.AuditLogRepository;
import com.Leadservices.API.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository auditLogRepository;
    private final TransactionRepository transactionRepository;

    public void logAction(String action, String performedBy, Long transactionId) {
        Transaction transaction = transactionRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setPerformedBy(performedBy);
        log.setTransaction(transaction);
        auditLogRepository.save(log);
    }
}