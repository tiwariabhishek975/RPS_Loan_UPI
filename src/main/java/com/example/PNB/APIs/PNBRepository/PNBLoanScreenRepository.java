package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.PNBLoanScreenEntity;

public interface PNBLoanScreenRepository extends JpaRepository<PNBLoanScreenEntity, Long> {
    Optional<PNBLoanScreenEntity> findByMobileNumber(String mobileNumber);

}
