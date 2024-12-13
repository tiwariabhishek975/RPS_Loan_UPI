package com.example.PNB.APIs.pnbModelFiles;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class PNBAuthOTPRequest {

	
	
	@NotBlank(message = "Mobile number cannot be blank")
    @Pattern(regexp = "\\d{10}", message = "Invalid mobile number")
    private String mobileNumber;

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
	
	
}
