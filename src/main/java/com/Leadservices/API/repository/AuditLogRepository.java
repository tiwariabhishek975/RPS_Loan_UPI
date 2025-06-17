package com.Leadservices.API.repository;

import com.Leadservices.API.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    // Custom query methods (if needed)
}
