package com.example.PNB.APIs.pnbServices;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBLoanScreenEntity;
import com.example.PNB.APIs.PNBRepository.PNBLoanScreenRepository;
import com.example.PNB.APIs.pnbModelFiles.OTPRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBLoanScreenRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBLoanScreenResponse;

@Service
public class PNBLoanScreenService {
	
	
	 @Autowired
	    private PNBLoanScreenRepository pnbLoanScreenRepository;

	    public PNBLoanScreenResponse generateOtp(String mobileNumber) {
	        String otp = String.format("%04d", new Random().nextInt(10000));
	        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);
	        
	        
	        PNBLoanScreenEntity pnbLoanScreenEntity = pnbLoanScreenRepository.findByMobileNumber(mobileNumber)
	                .orElse(new PNBLoanScreenEntity());
	        pnbLoanScreenEntity.setMobileNumber(mobileNumber);
	        pnbLoanScreenEntity.setOtp(otp);
	        pnbLoanScreenEntity.setOtpExpiry(expiryTime);

	        pnbLoanScreenRepository.save(pnbLoanScreenEntity);

	        // Simulate OTP sending
	        System.out.println("OTP for " + mobileNumber + ": " + otp);

	        return new PNBLoanScreenResponse("OTP sent successfully", true);
	    }

	    
	    
	    public PNBLoanScreenResponse validateOtp(OTPRequest otpRequest) {
	        Optional<PNBLoanScreenEntity> pnbLoanScreenEntityOpt = pnbLoanScreenRepository.findByMobileNumber(otpRequest.getMobileNumber());

	        if (pnbLoanScreenEntityOpt.isEmpty()) {
	            return new PNBLoanScreenResponse("Mobile number not found", false);
	        }

	        PNBLoanScreenEntity pnbLoanScreenEntity = pnbLoanScreenEntityOpt.get();

	        if (!pnbLoanScreenEntity.getOtp().equals(otpRequest.getOtp())) {
	            return new PNBLoanScreenResponse("Invalid OTP", false);
	        }

	        if (pnbLoanScreenEntity.getOtpExpiry().isBefore(LocalDateTime.now())) {
	            return new PNBLoanScreenResponse("OTP expired", false);
	        }

	        return new PNBLoanScreenResponse("OTP validated successfully", true);
	    }

	    
	    
	    public PNBLoanScreenResponse submitLoanDetails(PNBLoanScreenRequest pnbLoanScreenRequest) {
	    	PNBLoanScreenEntity pnbLoanScreenEntity = new PNBLoanScreenEntity();
	    	pnbLoanScreenEntity.setLoanType(pnbLoanScreenRequest.getLoanType());
	    	pnbLoanScreenEntity.setMobileNumber(pnbLoanScreenRequest.getMobileNumber());
	    	pnbLoanScreenEntity.setProspectFirstName(pnbLoanScreenRequest.getProspectFirstName());
	    	pnbLoanScreenEntity.setProspectLastName(pnbLoanScreenRequest.getProspectLastName());
	    	pnbLoanScreenEntity.setPermanentAddress(pnbLoanScreenRequest.getPermanentAddress());
	    	pnbLoanScreenEntity.setCurrentAddress(pnbLoanScreenRequest.getCurrentAddress());
	    	pnbLoanScreenEntity.setPanNumber(pnbLoanScreenRequest.getPanNumber());
	    	pnbLoanScreenEntity.setAadhaarNumber(pnbLoanScreenRequest.getAadhaarNumber());
	    	pnbLoanScreenEntity.setDrivingLicense(pnbLoanScreenRequest.getDrivingLicense());
	    	pnbLoanScreenEntity.setVoterId(pnbLoanScreenRequest.getVoterId());
	    	pnbLoanScreenEntity.setRationCard(pnbLoanScreenRequest.getRationCard());
	    	pnbLoanScreenEntity.setOccupation(pnbLoanScreenRequest.getOccupation());
	    	pnbLoanScreenEntity.setPanImage(pnbLoanScreenRequest.getPanImage());
	    	pnbLoanScreenEntity.setAadhaarImage(pnbLoanScreenRequest.getAadhaarImage());
	    	pnbLoanScreenEntity.setDrivingLicenseImage(pnbLoanScreenRequest.getDrivingLicenseImage());
	    	pnbLoanScreenEntity.setVoterIdImage(pnbLoanScreenRequest.getVoterIdImage());
	    	pnbLoanScreenEntity.setRationCardImage(pnbLoanScreenRequest.getRationCardImage());

	    	pnbLoanScreenRepository.save(pnbLoanScreenEntity);
	        return new PNBLoanScreenResponse("Loan details submitted successfully", true);
	    }
}
