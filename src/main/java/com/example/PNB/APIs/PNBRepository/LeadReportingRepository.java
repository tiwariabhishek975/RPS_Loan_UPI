package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.LeadReportingEntity;

public interface LeadReportingRepository extends JpaRepository<LeadReportingEntity, Long> {
    boolean existsByMobileNumber(String mobileNumber);
}