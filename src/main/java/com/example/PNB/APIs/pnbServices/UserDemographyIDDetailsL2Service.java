package com.example.PNB.APIs.pnbServices;

import java.util.Optional;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;
import com.example.PNB.APIs.PNBRepository.UserDemographyIDDetailsL2Repository;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Response;

@Service
public class UserDemographyIDDetailsL2Service {

    private final UserDemographyIDDetailsL2Repository repository;

    @Autowired
    public UserDemographyIDDetailsL2Service(UserDemographyIDDetailsL2Repository repository) {
        this.repository = repository;
    }

    @Transactional // Ensures that the operation runs within a transaction
    public UserDemographyIDDetailsL2Response createOrUpdateUser(UserDemographyIDDetailsL2Request request) {
        Optional<UserDemographyIDDetailsL2Entity> existingUser = repository.findByMobileNumber(request.getMobileNumber());
        UserDemographyIDDetailsL2Response response = new UserDemographyIDDetailsL2Response();

        if (existingUser.isPresent()) {
            response.setMessage("Mobile number already exists.");
            response.setUser(existingUser.get());
        } else {
            UserDemographyIDDetailsL2Entity newUser = new UserDemographyIDDetailsL2Entity();
            newUser.setKamId(request.getKamId());
            newUser.setMobileNumber(request.getMobileNumber());
            newUser.setLevel(request.getLevel());
            newUser.setAadhaarCardPhoto(request.getAadhaarCardPhoto());
            newUser.setPanCardPhoto(request.getPanCardPhoto());
            newUser.setDlPhoto(request.getDlPhoto());
            newUser.setRationCardPhoto(request.getRationCardPhoto());

            UserDemographyIDDetailsL2Entity savedUser = repository.save(newUser);
            response.setMessage("New user created successfully.");
            response.setUser(savedUser);
        }

        return response;
    }
}