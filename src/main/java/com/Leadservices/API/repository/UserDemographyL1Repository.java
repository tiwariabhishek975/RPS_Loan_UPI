package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.UserDemographyL1Entity;

public interface UserDemographyL1Repository extends JpaRepository<UserDemographyL1Entity, Long> {

	UserDemographyL1Entity findByMobileNumber(String mobileNumber);
	
	

}
