package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.MLeadDedupeEntity;



public interface MLeadDedupeRepository extends JpaRepository<MLeadDedupeEntity, Long> {
    MLeadDedupeEntity findByMobileNumber(String mobileNumber);
}