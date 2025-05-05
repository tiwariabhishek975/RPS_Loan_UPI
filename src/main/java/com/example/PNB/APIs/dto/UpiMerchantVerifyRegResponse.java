package com.example.PNB.APIs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
@NoArgsConstructor
public class UpiMerchantVerifyRegResponse {
	private String message;
	private String terminalId;
    private String storeId;
    private String userName;
    private String mobileNumber;
    private Long userId;
    
	
	
	public UpiMerchantVerifyRegResponse(String message, String terminalId, String storeId, String userName,
			String mobileNumber, Long userId) {
		super();
		this.message = message;
		this.terminalId = terminalId;
		this.storeId = storeId;
		this.userName = userName;
		this.mobileNumber = mobileNumber;
		this.userId = userId;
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
	
    
    
}