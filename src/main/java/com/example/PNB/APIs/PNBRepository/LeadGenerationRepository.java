package com.example.PNB.APIs.PNBRepository;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;

public interface LeadGenerationRepository extends JpaRepository<LeadGenerationEntity, Long> {
    boolean existsByMobileNumber(String mobileNumber);
    
    
    
    List<LeadGenerationEntity> findByKamId(Integer kamId);

    List<LeadGenerationEntity> findByKamIdAndCreateDateBetween(Integer kamId, LocalDateTime startDate, LocalDateTime endDate);
}
