package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UserDemographyIDDetailsL2Entity;

@Repository
public interface UserDemographyIDDetailsL2Repository extends JpaRepository<UserDemographyIDDetailsL2Entity, String> {
	
}


