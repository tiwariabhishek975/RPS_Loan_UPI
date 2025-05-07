package com.example.PNB.APIs.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
@NoArgsConstructor
public class DisplayStaticQRResponse {
    private String tranxId;
    private String merchantId;
    private String mobileNumber;
    private String staticQr;
    private String qrType;
    private String message;
    private String storeId;
    private String terminalId;
    private String sqrIntend;
    private String amountRestrictionType;
    private String status;
    private LocalDateTime createdAt;
    private int responseStatus; // 1 = found, 0 = not found
    private LocalDateTime timestamp;
    
    
    
    
		public DisplayStaticQRResponse(String tranxId, String merchantId, String mobileNumber, String staticQr,
			String qrType, String message, String storeId, String terminalId, String sqrIntend,
			String amountRestrictionType, String status, LocalDateTime createdAt, int responseStatus,
			LocalDateTime timestamp) {
		super();
		this.tranxId = tranxId;
		this.merchantId = merchantId;
		this.mobileNumber = mobileNumber;
		this.staticQr = staticQr;
		this.qrType = qrType;
		this.message = message;
		this.storeId = storeId;
		this.terminalId = terminalId;
		this.sqrIntend = sqrIntend;
		this.amountRestrictionType = amountRestrictionType;
		this.status = status;
		this.createdAt = createdAt;
		this.responseStatus = responseStatus;
		this.timestamp = timestamp;
	}
		public int getResponseStatus() {
		return responseStatus;
	}
	public void setResponseStatus(int responseStatus) {
		this.responseStatus = responseStatus;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
		public String getTranxId() {
		return tranxId;
	}
	public void setTranxId(String tranxId) {
		this.tranxId = tranxId;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getStaticQr() {
		return staticQr;
	}
	public void setStaticQr(String staticQr) {
		this.staticQr = staticQr;
	}
	public String getQrType() {
		return qrType;
	}
	public void setQrType(String qrType) {
		this.qrType = qrType;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getStoreId() {
		return storeId;
	}
	public void setStoreId(String storeId) {
		this.storeId = storeId;
	}
	public String getTerminalId() {
		return terminalId;
	}
	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}
	public String getSqrIntend() {
		return sqrIntend;
	}
	public void setSqrIntend(String sqrIntend) {
		this.sqrIntend = sqrIntend;
	}
	public String getAmountRestrictionType() {
		return amountRestrictionType;
	}
	public void setAmountRestrictionType(String amountRestrictionType) {
		this.amountRestrictionType = amountRestrictionType;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}