package com.example.PNB.APIs.pnbModelFiles;

import com.example.PNB.APIs.PNBEntity.UserOccupationDetailsL3Entity;

public class UserOccupationDetailsL3Response {
	
	
	private String message;
    private UserOccupationDetailsL3Entity employmentDetails;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public UserOccupationDetailsL3Entity getEmploymentDetails() {
		return employmentDetails;
	}
	public void setEmploymentDetails(UserOccupationDetailsL3Entity employmentDetails) {
		this.employmentDetails = employmentDetails;
	}
    
    
    
    
    

}
