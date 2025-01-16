package com.example.PNB.APIs.PNBRepository;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.LoanLeadEntity;

@Repository
public interface LoanLeadRepository extends JpaRepository<LoanLeadEntity, Long> {
    // Find by KAM ID
    List<LoanLeadEntity> findByKamId(Integer kamId);

 // Find by KAM ID and Date Range
    List<LoanLeadEntity> findByKamIdAndCreateDateBetween(Integer kamId, LocalDateTime startDate, LocalDateTime endDate);


    }