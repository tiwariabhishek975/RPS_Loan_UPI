package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;

public interface LeadGenerationRepository extends JpaRepository<LeadGenerationEntity, Long> {
    boolean existsByMobileNumber(String mobileNumber);
}