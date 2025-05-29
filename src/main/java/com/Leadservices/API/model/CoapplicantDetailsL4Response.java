package com.Leadservices.API.model;

import com.Leadservices.API.entity.CoapplicantDetailsL4Entity;

public class CoapplicantDetailsL4Response {
	
	
	private String message;
    private CoapplicantDetailsL4Entity coapplicantDetails;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public CoapplicantDetailsL4Entity getCoapplicantDetails() {
		return coapplicantDetails;
	}
	public void setCoapplicantDetails(CoapplicantDetailsL4Entity coapplicantDetails) {
		this.coapplicantDetails = coapplicantDetails;
	}
    
    
    

}
