package com.example.PNB.APIs.pnbServices;
import com.example.PNB.APIs.PNBEntity.PNBAuthOTPEntity;
import com.example.PNB.APIs.PNBRepository.PNBAuthOTPRepository;
import com.example.PNB.APIs.pnbModelFiles.OtpValidationRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPResponse;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class PNBAuthOTPService {

    @Autowired
    private PNBAuthOTPRepository pnbAuthOTPRepository;

    public PNBAuthOTPResponse generateOtp(PNBAuthOTPRequest pnbAuthOTPRequest) {
        String mobileNumber = pnbAuthOTPRequest.getMobileNumber();

        // Generate a random 4-digit OTP
        String otp = String.format("%04d", new Random().nextInt(10000));
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

        // Retrieve or create a new entity for the mobile number
        PNBAuthOTPEntity pnbAuthOTPEntity = pnbAuthOTPRepository.findByMobileNumber(mobileNumber)
                .orElse(new PNBAuthOTPEntity());
        pnbAuthOTPEntity.setMobileNumber(mobileNumber);
        pnbAuthOTPEntity.setOtp(otp);
        pnbAuthOTPEntity.setExpiryTime(expiryTime);

        // Save to the repository
        pnbAuthOTPRepository.save(pnbAuthOTPEntity);

        // Simulate SMS sending (can replace with actual SMS gateway integration)
        System.out.println("Simulated SMS sent with OTP: " + otp + " to mobile number: " + mobileNumber);

        return new PNBAuthOTPResponse("OTP sent successfully", true);
    }
    public PNBAuthOTPResponse validateOtp(OtpValidationRequest otpValidationRequest) {
        String mobileNumber = otpValidationRequest.getMobileNumber();
        String otp = otpValidationRequest.getOtp();

        // Retrieve the OTP record from the database
        Optional<PNBAuthOTPEntity> optionalEntity = pnbAuthOTPRepository.findByMobileNumber(mobileNumber);

        if (!optionalEntity.isPresent()) {
            return new PNBAuthOTPResponse("Invalid mobile number or OTP", false);
        }

        PNBAuthOTPEntity pnbAuthOTPEntity = optionalEntity.get();

        // Validate OTP
        if (!pnbAuthOTPEntity.getOtp().equals(otp)) {
            return new PNBAuthOTPResponse("Invalid OTP", false);
        }

        // Check if OTP is expired
        if (pnbAuthOTPEntity.getExpiryTime().isBefore(LocalDateTime.now())) {
            return new PNBAuthOTPResponse("OTP has expired", false);
        }

        // Delete the OTP record after successful validation
        pnbAuthOTPRepository.delete(pnbAuthOTPEntity);

        return new PNBAuthOTPResponse("OTP validated successfully", true);
    }
    
    
    
}