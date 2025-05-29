package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.PNBDedupeMobileUserEntity;

public interface PNBDedupeMobileUserRepository extends JpaRepository<PNBDedupeMobileUserEntity, String> {

	PNBDedupeMobileUserEntity findByMobileNumber(String mobileNumber);

}
