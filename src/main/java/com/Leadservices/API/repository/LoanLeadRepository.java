package com.Leadservices.API.repository;

import java.time.LocalDateTime;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.LoanLeadEntity;

@Repository
public interface LoanLeadRepository extends JpaRepository<LoanLeadEntity, Long> {
    // Find by KAM ID
    List<LoanLeadEntity> findByKamId(Integer kamId);

 // Find by KAM ID and Date Range
    List<LoanLeadEntity> findByKamIdAndCreateDateBetween(Integer kamId, LocalDateTime startDate, LocalDateTime endDate);


    }