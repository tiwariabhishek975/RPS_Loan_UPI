package com.Leadservices.API.model;

import com.Leadservices.API.entity.UserLoanLeadEntity;

public class UserLoanLeadResponse {
	
	
	private String message;
    private UserLoanLeadEntity user;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public UserLoanLeadEntity getUser() {
		return user;
	}
	public void setUser(UserLoanLeadEntity user) {
		this.user = user;
	}
    
    
    

}
