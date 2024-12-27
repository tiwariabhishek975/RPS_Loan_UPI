package com.example.PNB.APIs.pnbModelFiles;

import jakarta.validation.constraints.NotBlank;

public class OtpValidationRequest {
	
	@NotBlank(message = "Mobile number cannot be blank")
	 private String mobileNumber;
	@NotBlank(message = "OTP cannot be blank")
	    private String otp;
		public String getMobileNumber() {
			return mobileNumber;
		}
		public void setMobileNumber(String mobileNumber) {
			this.mobileNumber = mobileNumber;
		}
		public String getOtp() {
			return otp;
		}
		public void setOtp(String otp) {
			this.otp = otp;
		}
	    
	    
	    
	    
	    

}
