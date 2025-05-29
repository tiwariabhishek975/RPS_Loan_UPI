package com.Leadservices.API.repository;

import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.CustomerLeadEntity;



@Repository
public interface CustomerLeadRepository extends JpaRepository<CustomerLeadEntity, Long> {
    boolean existsByMobileNumber(String mobileNumber);

    Optional<CustomerLeadEntity> findByMobileNumber(String mobileNumber);
    
    
    List<CustomerLeadEntity> findByKamId(Integer kamId);

    List<CustomerLeadEntity> findByCreateDateBetween(LocalDateTime startDate, LocalDateTime endDate);
}