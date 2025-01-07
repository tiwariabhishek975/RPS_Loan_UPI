package com.example.PNB.APIs.pnbServices;

import java.util.Optional;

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

    
    
    public PNBDedupeMobileUserResponse dedupeMobileUser(PNBDedupeMobileUserRequest request) {
        Optional<PNBDedupeMobileUserEntity> existingUser = repository.findByMobileNumber(request.getMobileNumber());

        PNBDedupeMobileUserResponse response = new PNBDedupeMobileUserResponse();
        if (existingUser.isPresent()) {
            response.setMessage("Mobile number already exists.");
            response.setUser(existingUser.get());
        } else {
        	PNBDedupeMobileUserEntity newUser = new PNBDedupeMobileUserEntity();
            newUser.setMobileNumber(request.getMobileNumber());
            newUser.setUserName(request.getUserName());

            PNBDedupeMobileUserEntity savedUser = repository.save(newUser);

            response.setMessage("New mobile user created successfully.");
            response.setUser(savedUser);
        }

        return response;
    }
	
	
	

}
