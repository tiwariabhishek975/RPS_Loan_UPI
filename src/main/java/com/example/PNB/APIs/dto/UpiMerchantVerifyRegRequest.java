package com.example.PNB.APIs.dto;

import lombok.Data;

@Data
public class UpiMerchantVerifyRegRequest {
	
	private String mobileNo;

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	
	
	
}