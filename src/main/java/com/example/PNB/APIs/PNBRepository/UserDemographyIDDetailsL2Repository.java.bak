package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;

public interface UserDemographyIDDetailsL2Repository extends JpaRepository<UserDemographyIDDetailsL2Entity, Long> {

    Optional<UserDemographyIDDetailsL2Entity> findByMobileNumber(String mobileNumber);

    boolean existsByMobileNumber(String mobileNumber);

}
