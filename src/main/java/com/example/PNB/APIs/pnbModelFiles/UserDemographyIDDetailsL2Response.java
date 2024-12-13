package com.example.PNB.APIs.pnbModelFiles;

import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;

public class UserDemographyIDDetailsL2Response {
	
	
	private String message;
    private UserDemographyIDDetailsL2Entity user;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public UserDemographyIDDetailsL2Entity getUser() {
		return user;
	}
	public void setUser(UserDemographyIDDetailsL2Entity user) {
		this.user = user;
	}


}
