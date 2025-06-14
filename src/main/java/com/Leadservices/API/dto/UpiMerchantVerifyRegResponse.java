package com.Leadservices.API.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpiMerchantVerifyRegResponse {
	private String message;
	private String terminalId;
	private String merchantId;
    private String storeId;
    private String userName;
    private String mobileNumber;
    private Long userId;
    private String status;
    private LocalDateTime timestamp;
	
	
	public UpiMerchantVerifyRegResponse(String message, String terminalId, String merchantId, String storeId,
			String userName, String mobileNumber, Long userId, String status, LocalDateTime timestamp) {
		super();
		this.message = message;
		this.terminalId = terminalId;
		this.merchantId = merchantId;
		this.storeId = storeId;
		this.userName = userName;
		this.mobileNumber = mobileNumber;
		this.userId = userId;
		this.status = status;
		this.timestamp = timestamp;
	}



	public String getMerchantId() {
		return merchantId;
	}



	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}



	public String getMessage() {
		return message;
	}



	public void setMessage(String message) {
		this.message = message;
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



	public String getUserName() {
		return userName;
	}



	public void setUserName(String userName) {
		this.userName = userName;
	}



	public String getMobileNumber() {
		return mobileNumber;
	}



	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}



	public Long getUserId() {
		return userId;
	}



	public void setUserId(Long userId) {
		this.userId = userId;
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
	
	
	
    
    
}