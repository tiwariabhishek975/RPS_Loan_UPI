package com.example.PNB.APIs.pnbServices;

import java.util.List;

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
            newUser.setKamId(request.getKamId());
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
    
    
  /*  // Fetch all users
    public List<UserResponse> getAllUsers() {
        List<UserDemographyL1Entity> entities = repository.findAll();
        return entities.stream()
                .map(this::mapEntityToResponse)
                .collect(Collectors.toList());
    }

 // Fetch user by mobile number
    public UserDemographyL1Response getUserByMobileNumber(String mobileNumber) {
        Optional<UserDemographyL1Entity> user = repository.findByMobileNumber(mobileNumber);
        UserDemographyL1Response response = new UserDemographyL1Response();

        if (user.isPresent()) {
            response.setMessage("User found.");
            response.setUser(mapEntityToResponse(user.get()));
        } else {
            response.setMessage("User not found.");
        }

        return response;
    }
    
    
 // Map entity to response
    private UserResponse mapEntityToResponse(UserDemographyL1Entity entity) {
        UserResponse response = new UserResponse();
        response.setId(entity.getId());
        response.setFirstname(entity.getFirstname());
        response.setLastname(entity.getLastname());
        response.setMobileNumber(entity.getMobileNumber());
        response.setDob(entity.getDob());
        response.setGender(entity.getGender());
        response.setFathername(entity.getFathername());
        response.setMothername(entity.getMothername());
        response.setCurrAdd(entity.getCurrAdd());
        response.setCurrcity(entity.getCurrcity());
        response.setCurrstate(entity.getCurrstate());
        response.setCurrpincode(entity.getCurrpincode());
        response.setPerAdd(entity.getPerAdd());
        response.setPercity(entity.getPercity());
        response.setPerstate(entity.getPerstate());
        response.setPerpincode(entity.getPerpincode());
        response.setAadharnum(entity.getAadharnum());
        response.setPannumber(entity.getPannumber());
        response.setDlnumber(entity.getDlnumber());
        response.setVoteridnum(entity.getVoteridnum());
        return response;
    }
    */
    
    
}