package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.Leadservices.API.entity.PNBResidenttypeEntity;

@Service
public interface PNBResidenttypeRepository extends JpaRepository<PNBResidenttypeEntity, Long> {
	
	
	

}
