package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.CoapplicantDetailsL4Entity;

public interface CoapplicantDetailsL4Repository extends JpaRepository<CoapplicantDetailsL4Entity, Long> {
    Optional<CoapplicantDetailsL4Entity> findByMobileNumber(String mobileNumber);
}