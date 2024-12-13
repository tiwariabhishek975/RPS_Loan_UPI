package com.example.PNB.APIs.pnbModelFiles;

import com.example.PNB.APIs.PNBEntity.LeadReportingEntity;

import lombok.Data;

@Data
public class LeadReportingResponse {
    private String message;
    private Long userId;
    private Long id; 
    
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	private LeadReportingEntity Userdetails;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public LeadReportingEntity getUserdetails() {
		return Userdetails;
	}
	public void setUserdetails(LeadReportingEntity userdetails) {
		Userdetails = userdetails;
	}
    
    
    
}