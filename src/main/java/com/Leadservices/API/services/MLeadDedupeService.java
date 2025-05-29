package com.Leadservices.API.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Leadservices.API.entity.MLeadDedupeEntity;
import com.Leadservices.API.model.MLeadDedupeRequest;
import com.Leadservices.API.model.MLeadDedupeResponse;
import com.Leadservices.API.repository.MLeadDedupeRepository;
@Service
public class MLeadDedupeService {
	
	
	private final MLeadDedupeRepository repository;

    @Autowired
    public MLeadDedupeService(MLeadDedupeRepository repository) {
        this.repository = repository;
    }

    public MLeadDedupeResponse checkMobileNumber(MLeadDedupeRequest request) {
    	String mobileNumber = request.getMobileNumber();
        MLeadDedupeEntity existingEntity = repository.findByMobileNumber(mobileNumber);
        
        
        
        
        MLeadDedupeResponse response = new MLeadDedupeResponse();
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
