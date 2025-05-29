package com.Leadservices.API.services;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.Leadservices.API.entity.PNBDedupeMobileUserEntity;
import com.Leadservices.API.model.PNBDedupeMobileUserRequest;
import com.Leadservices.API.model.PNBDedupeMobileUserResponse;
import com.Leadservices.API.repository.PNBDedupeMobileUserRepository;

@Service
public class PNBDedupeMobileUserService {
	
	
	private final PNBDedupeMobileUserRepository repository;

    @Autowired
    public PNBDedupeMobileUserService(PNBDedupeMobileUserRepository repository) {
        this.repository = repository;
    }

    public PNBDedupeMobileUserResponse checkMobileNumber(PNBDedupeMobileUserRequest request) {
    	String mobileNumber = request.getMobileNumber();
    	PNBDedupeMobileUserEntity existingEntity = repository.findByMobileNumber(mobileNumber);
        
        
        
        
    	PNBDedupeMobileUserResponse response = new PNBDedupeMobileUserResponse();
        if (existingEntity != null) {
            response.setExists(true);
            response.setMessage("Mobile number already exists in the database.");
        } else {
            response.setExists(false);
            response.setMessage("Mobile number is not found in the database.");
        }

        return response;
    }

    

}
