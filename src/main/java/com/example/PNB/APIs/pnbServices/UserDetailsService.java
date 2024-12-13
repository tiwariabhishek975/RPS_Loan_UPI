package com.example.PNB.APIs.pnbServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.UserDetailsEntity;
import com.example.PNB.APIs.PNBRepository.UserDetailsRepository;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsRequest;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsResponse;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class UserDetailsService {

    private static final Logger logger = LogManager.getLogger(UserDetailsService.class);

    private final UserDetailsRepository repository;

    @Autowired
    public UserDetailsService(UserDetailsRepository repository) {
        this.repository = repository;
    }

    public UserDetailsResponse createOrUpdateUser(UserDetailsRequest request) {
        logger.info("Processing request to create or update user details for mobile number: {}", request.getMobileNumber());

        // Check if the user already exists by mobile number
        Optional<UserDetailsEntity> existingUser = repository.findByMobileNumber(request.getMobileNumber());
        UserDetailsResponse response = new UserDetailsResponse();

        if (existingUser.isPresent()) {
            logger.warn("Mobile number {} already exists. Fetching user details.", request.getMobileNumber());
            response.setMessage("Mobile number already exists.");
            response.setUserDetails(existingUser.get());
        } else {
            // Creating a new user
            logger.info("Creating new user details for mobile number: {}", request.getMobileNumber());
            UserDetailsEntity newUser = new UserDetailsEntity();

            // Populate entity from request
            newUser.setMobileNumber(request.getMobileNumber());
            newUser.setFirstName(request.getFirstName());
            newUser.setLastName(request.getLastName());
            newUser.setEmail(request.getEmail());
            newUser.setGender(request.getGender());
            newUser.setDateOfBirth(request.getDateOfBirth());
            newUser.setAddress(request.getAddress());

            // Save to the database
            UserDetailsEntity savedUser = repository.save(newUser);
            response.setMessage("New user details created successfully.");
            response.setUserDetails(savedUser);
            logger.info("User details saved successfully for mobile number: {}", request.getMobileNumber());
        }

        return response;
    }

    public UserDetailsResponse getUserByMobileNumber(String mobileNumber) {
        logger.info("Fetching user details for mobile number: {}", mobileNumber);

        Optional<UserDetailsEntity> user = repository.findByMobileNumber(mobileNumber);
        UserDetailsResponse response = new UserDetailsResponse();

        if (user.isPresent()) {
            response.setMessage("User details retrieved successfully.");
            response.setUserDetails(user.get());
            logger.info("User details found for mobile number: {}", mobileNumber);
        } else {
            logger.warn("No user found for mobile number: {}", mobileNumber);
            response.setMessage("No user found for the provided mobile number.");
        }

        return response;
    }
}