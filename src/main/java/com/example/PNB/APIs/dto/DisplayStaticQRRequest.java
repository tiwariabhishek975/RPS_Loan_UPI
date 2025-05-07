package com.example.PNB.APIs.dto;

import lombok.Data;

@Data
public class DisplayStaticQRRequest {
    private String mobileNumber;
    private String merchantId;
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
    
    
    
}
