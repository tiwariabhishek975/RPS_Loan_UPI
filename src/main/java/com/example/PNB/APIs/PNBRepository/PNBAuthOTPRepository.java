package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.PNBAuthOTPEntity;

public interface PNBAuthOTPRepository extends JpaRepository<PNBAuthOTPEntity, Long> {
    Optional<PNBAuthOTPEntity> findByMobileNumber(String mobileNumber);

}
