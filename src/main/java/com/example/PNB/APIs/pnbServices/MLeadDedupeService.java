package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.MLeadDedupeEntity;
import com.example.PNB.APIs.PNBRepository.MLeadDedupeRepository;
import com.example.PNB.APIs.pnbModelFiles.MLeadDedupeRequest;
import com.example.PNB.APIs.pnbModelFiles.MLeadDedupeResponse;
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
