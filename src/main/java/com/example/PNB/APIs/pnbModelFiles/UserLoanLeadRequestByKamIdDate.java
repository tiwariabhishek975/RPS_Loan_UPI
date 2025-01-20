package com.example.PNB.APIs.pnbModelFiles;

import lombok.Data;

@Data
public class UserLoanLeadRequestByKamIdDate {
	
	
	private Integer kamId;
    private String startDate; // Ensure it's ISO-8601 format
    private String endDate;
	public Integer getKamId() {
		return kamId;
	}
	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
    
    
    

}
