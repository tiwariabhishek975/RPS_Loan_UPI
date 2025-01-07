package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.UserDemographyL1Entity;

public interface UserDemographyL1Repository extends JpaRepository<UserDemographyL1Entity, Long> {

	UserDemographyL1Entity findByMobileNumber(String mobileNumber);
	
	

}
