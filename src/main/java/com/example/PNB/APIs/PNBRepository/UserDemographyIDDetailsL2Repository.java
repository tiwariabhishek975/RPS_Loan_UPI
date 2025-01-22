package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;

@Repository
public interface UserDemographyIDDetailsL2Repository extends JpaRepository<UserDemographyIDDetailsL2Entity, Integer> {
	
}


