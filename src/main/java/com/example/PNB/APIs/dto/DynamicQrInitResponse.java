package com.example.PNB.APIs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
@NoArgsConstructor
public class DynamicQrInitResponse {
    private String status;
    private String qrString;
    private String tranxId;
    private String merchantOrderId;
    
    
	
	public DynamicQrInitResponse(String status, String qrString, String tranxId, String merchantOrderId) {
		super();
		this.status = status;
		this.qrString = qrString;
		this.tranxId = tranxId;
		this.merchantOrderId = merchantOrderId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getQrString() {
		return qrString;
	}
	public void setQrString(String qrString) {
		this.qrString = qrString;
	}
	
	public String getTranxId() {
		return tranxId;
	}
	public void setTranxId(String tranxId) {
		this.tranxId = tranxId;
	}
	public String getMerchantOrderId() {
		return merchantOrderId;
	}
	public void setMerchantOrderId(String merchantOrderId) {
		this.merchantOrderId = merchantOrderId;
	}
    
    
}
