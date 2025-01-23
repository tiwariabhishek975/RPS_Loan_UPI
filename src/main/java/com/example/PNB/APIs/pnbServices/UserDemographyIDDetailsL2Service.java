package com.example.PNB.APIs.pnbServices;

import java.util.Base64;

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

    	// Decode and handle errors for each Base64 string
        entity.setAadhaarCardPhoto(decodeBase64(request.getAadhaarCardPhoto()));
        entity.setDlPhoto(decodeBase64(request.getDlPhoto()));
        entity.setPanCardPhoto(decodeBase64(request.getPanCardPhoto()));
        entity.setRationCardPhoto(decodeBase64(request.getRationCardPhoto()));

        return repository.save(entity);
    }
    
    
    private byte[] decodeBase64(String base64String) {
        if (base64String == null || base64String.trim().isEmpty()) {
            return null;
        }
        try {
            return Base64.getDecoder().decode(base64String);
        } catch (IllegalArgumentException e) {
            // Log the error and return null to avoid crashing the application
            System.err.println("Invalid Base64 input: " + base64String);
            return null;
        }
}
}