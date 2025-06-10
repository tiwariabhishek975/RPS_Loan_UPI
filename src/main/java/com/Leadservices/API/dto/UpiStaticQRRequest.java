package com.Leadservices.API.dto;

import lombok.Data;

@Data
public class UpiStaticQRRequest {
	private String mobileNo;

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	
	
	
    
}
