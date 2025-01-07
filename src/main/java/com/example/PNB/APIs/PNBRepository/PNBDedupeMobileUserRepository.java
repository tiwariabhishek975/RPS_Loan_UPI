package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.PNBDedupeMobileUserEntity;

public interface PNBDedupeMobileUserRepository extends JpaRepository<PNBDedupeMobileUserEntity, Long> {

	PNBDedupeMobileUserEntity findByMobileNumber(String mobileNumber);

}
