package com.example.PNB.APIs.dto;

import lombok.Data;

@Data
public class UpiStaticQRRequest {
	private String merchantId;
    private String storeId;
    private String orderId;
    private String message;
    private String amountRestrictionType;
    private long activeTill;
    //@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    //private LocalDate activeTill;
    private String mobileNumber; // For internal linking
    
    
    
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getAmountRestrictionType() {
		return amountRestrictionType;
	}
	public void setAmountRestrictionType(String amountRestrictionType) {
		this.amountRestrictionType = amountRestrictionType;
	}
	
	
	public long getActiveTill() {
		return activeTill;
	}
	public void setActiveTill(long activeTill) {
		this.activeTill = activeTill;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	
    
}
