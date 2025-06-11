package com.Leadservices.API.dto;

import java.time.LocalDateTime;

public class RegisterMerchantWithBankResponse {
    private String message;
    private String mobileNo;
    private String merchantId;
    private String terminalId;
    private String storeId;
    private String status;
    private LocalDateTime timestamp;
	public RegisterMerchantWithBankResponse(String message, String mobileNo, String merchantId, String terminalId,
			String storeId, String status, LocalDateTime timestamp) {
		super();
		this.message = message;
		this.mobileNo = mobileNo;
		this.merchantId = merchantId;
		this.terminalId = terminalId;
		this.storeId = storeId;
		this.status = status;
		this.timestamp = timestamp;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
    

    // Constructor, Getters, Setters
}
