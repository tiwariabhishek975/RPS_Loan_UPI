package com.Leadservices.API.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.PNBAuthOTPEntity;

public interface PNBAuthOTPRepository extends JpaRepository<PNBAuthOTPEntity, Long> {

    Optional<PNBAuthOTPEntity> findByMobileNumber(String mobileNumber);
}