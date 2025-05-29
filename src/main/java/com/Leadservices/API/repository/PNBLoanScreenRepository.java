package com.Leadservices.API.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.PNBLoanScreenEntity;

public interface PNBLoanScreenRepository extends JpaRepository<PNBLoanScreenEntity, Long> {
    Optional<PNBLoanScreenEntity> findByMobileNumber(String mobileNumber);

}
