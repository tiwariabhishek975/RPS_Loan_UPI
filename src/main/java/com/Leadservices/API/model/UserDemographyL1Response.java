package com.Leadservices.API.model;

import com.Leadservices.API.entity.UserDemographyL1Entity;

public class UserDemographyL1Response {
	
	
	 private String message;
	    private UserDemographyL1Entity user;
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public UserDemographyL1Entity getUser() {
			return user;
		}
		public void setUser(UserDemographyL1Entity user) {
			this.user = user;
		}
		
	    
	    
	    

}
