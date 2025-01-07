package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.PNBDedupeMobileUserEntity;

public interface PNBDedupeMobileUserRepository extends JpaRepository<PNBDedupeMobileUserEntity, Long> {

    Optional<PNBDedupeMobileUserEntity> findByMobileNumber(String mobileNumber);

    boolean existsByMobileNumber(String mobileNumber);

}
