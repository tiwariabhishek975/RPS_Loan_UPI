package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBResidenttypeEntity;

@Service
public interface PNBResidenttypeRepository extends JpaRepository<PNBResidenttypeEntity, Long> {
	
	
	

}
