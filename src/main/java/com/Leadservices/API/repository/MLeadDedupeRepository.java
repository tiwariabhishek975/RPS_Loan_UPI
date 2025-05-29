package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.MLeadDedupeEntity;



public interface MLeadDedupeRepository extends JpaRepository<MLeadDedupeEntity, Long> {
    MLeadDedupeEntity findByMobileNumber(String mobileNumber);
}