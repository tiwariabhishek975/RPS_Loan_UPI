package com.example.PNB.APIs.pnbServices;

import com.example.PNB.APIs.PNBEntity.PNBAuthOTPEntity;

import com.example.PNB.APIs.PNBRepository.PNBAuthOTPRepository;
import com.example.PNB.APIs.pnbModelFiles.OtpValidationRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class PNBAuthOTPService {

    @Autowired
    private PNBAuthOTPRepository pnbAuthOTPRepository;

    // Method to generate and send OTP
    public PNBAuthOTPResponse generateOtp(PNBAuthOTPRequest pnbAuthOTPRequest) {
        String mobileNumber = pnbAuthOTPRequest.getMobileNumber();

        // Generate a random 4-digit OTP
        String otp = String.format("%04d", new Random().nextInt(10000));
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);

        // Save or update the OTP in the database
        PNBAuthOTPEntity pnbAuthOTPEntity = pnbAuthOTPRepository.findByMobileNumber(mobileNumber)
                .orElse(new PNBAuthOTPEntity());
        pnbAuthOTPEntity.setMobileNumber(mobileNumber);
        pnbAuthOTPEntity.setOtp(otp);
        pnbAuthOTPEntity.setExpiryTime(expiryTime);

        pnbAuthOTPRepository.save(pnbAuthOTPEntity);

        // Simulated SMS sending (you can integrate with an SMS gateway here)
        System.out.println("OTP for " + mobileNumber + ": " + otp);

        return new PNBAuthOTPResponse("OTP sent successfully", true);
    }

    // Method to validate OTP
    public PNBAuthOTPResponse validateOtp(OtpValidationRequest otpValidationRequest) {
        String mobileNumber = otpValidationRequest.getMobileNumber();
        String otp = otpValidationRequest.getOtp();

        // Retrieve OTP record for the given mobile number
        Optional<PNBAuthOTPEntity> optionalEntity = pnbAuthOTPRepository.findByMobileNumber(mobileNumber);

        if (optionalEntity.isEmpty()) {
            return new PNBAuthOTPResponse("Invalid mobile number or OTP", false);
        }

        PNBAuthOTPEntity pnbAuthOTPEntity = optionalEntity.get();

        // Check if the OTP matches
        if (!pnbAuthOTPEntity.getOtp().equals(otp)) {
            return new PNBAuthOTPResponse("Invalid OTP", false);
        }

        // Check if the OTP is expired
        if (pnbAuthOTPEntity.getExpiryTime().isBefore(LocalDateTime.now())) {
            return new PNBAuthOTPResponse("OTP has expired", false);
        }

        // Delete the OTP entry after successful validation
        pnbAuthOTPRepository.delete(pnbAuthOTPEntity);

        return new PNBAuthOTPResponse("OTP validated successfully", true);
    }
}
