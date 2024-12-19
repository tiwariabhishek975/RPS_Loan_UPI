package com.example.PNB.APIs.pnbServices;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserDemographyL1Entity;
import com.example.PNB.APIs.PNBRepository.UserDemographyL1Repository;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Response;

@Service
public class UserDemographyL1Service {

    private final UserDemographyL1Repository repository;

    @Autowired
    public UserDemographyL1Service(UserDemographyL1Repository repository) {
        this.repository = repository;
    }

    public UserDemographyL1Response createOrUpdateUser(UserDemographyL1Request request) {
        Optional<UserDemographyL1Entity> existingUser = repository.findByMobileNumber(request.getMobileNumber());

        UserDemographyL1Response response = new UserDemographyL1Response();
        if (existingUser.isPresent()) {
            response.setMessage("Mobile number already exists.");
            response.setUser(existingUser.get());
        } else {
            // Map all request fields to the entity
            UserDemographyL1Entity newUser = new UserDemographyL1Entity();
            newUser.setMobileNumber(request.getMobileNumber());
            newUser.setLevel(request.getLevel());
            newUser.setFirstname(request.getFirstname());
            newUser.setLastname(request.getLastname());
            newUser.setDob(request.getDob());
            newUser.setGender(request.getGender());
            newUser.setFathername(request.getFathername());
            newUser.setMothername(request.getMothername());
            newUser.setCurrAdd(request.getCurrAdd());
            newUser.setCurrcity(request.getCurrcity());
            newUser.setCurrstate(request.getCurrstate());
            newUser.setCurrpincode(request.getCurrpincode());
            newUser.setPerAdd(request.getPerAdd());
            newUser.setPercity(request.getPercity());
            newUser.setPerstate(request.getPerstate());
            newUser.setPerpincode(request.getPerpincode());
            newUser.setAadharnum(request.getAadharnum());
            newUser.setPannumber(request.getPannumber());
            newUser.setDlnumber(request.getDlnumber());
            newUser.setVoteridnum(request.getVoteridnum());

            UserDemographyL1Entity savedUser = repository.save(newUser);
            response.setMessage("New user created successfully.");
            response.setUser(savedUser);
        }

        return response;
    }
    
    
    public UserDemographyL1Response getUserByMobileNumber(String mobileNumber) {
        Optional<UserDemographyL1Entity> user = repository.findByMobileNumber(mobileNumber);
        UserDemographyL1Response response = new UserDemographyL1Response();

        if (user.isPresent()) {
            response.setMessage("User found.");
            response.setUser(user.get());
        } else {
            response.setMessage("User not found.");
        }

        return response;
    } 
}