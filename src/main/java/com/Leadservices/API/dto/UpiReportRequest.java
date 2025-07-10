package com.Leadservices.API.dto;

import java.time.LocalDate;

public class UpiReportRequest {
	
	
	private Long userId;
    private String reportType; // "DAILY" or "MONTHLY"
    private LocalDate reportDate;
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public LocalDate getReportDate() {
		return reportDate;
	}
	public void setReportDate(LocalDate reportDate) {
		this.reportDate = reportDate;
	}
    
    
    
    

}
