package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBDedupeMobileUserEntity;
import com.example.PNB.APIs.PNBRepository.PNBDedupeMobileUserRepository;
import com.example.PNB.APIs.pnbModelFiles.PNBDedupeMobileUserRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBDedupeMobileUserResponse;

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
