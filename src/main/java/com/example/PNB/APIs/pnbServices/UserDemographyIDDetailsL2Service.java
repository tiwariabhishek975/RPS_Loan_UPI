package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;
import com.example.PNB.APIs.PNBRepository.UserDemographyIDDetailsL2Repository;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Request;

@Service
public class UserDemographyIDDetailsL2Service {

    private final UserDemographyIDDetailsL2Repository repository;

    @Autowired
    public UserDemographyIDDetailsL2Service(UserDemographyIDDetailsL2Repository repository) {
        this.repository = repository;
    }

    @Transactional // Ensures that the operation runs within a transaction
    public UserDemographyIDDetailsL2Entity saveUserDetails(UserDemographyIDDetailsL2Request request) {
        
    	
    	UserDemographyIDDetailsL2Entity entity = new UserDemographyIDDetailsL2Entity();
    	entity.setMobileNumber(request.getMobileNumber());
        //entity.setKamId(request.getKamId());

    	entity.setAadhaarCardPhoto(request.getAadhaarCardPhoto());
    	entity.setDlPhoto(request.getDlPhoto());
    	entity.setPanCardPhoto(request.getPanCardPhoto());
    	entity.setRationCardPhoto(request.getRationCardPhoto());
    	entity.setVoteridPhoto(request.getVoteridPhoto());
            	

        return repository.save(entity);
    }

    
    
}