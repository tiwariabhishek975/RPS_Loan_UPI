package com.Leadservices.API.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpiStaticQRResponse {
	private boolean success;
    private String message;
    private StaticQrData data;
    
public UpiStaticQRResponse(boolean success, String message, StaticQrData data) {
		super();
		this.success = success;
		this.message = message;
		this.data = data;
	}

public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public StaticQrData getData() {
		return data;
	}
	public void setData(StaticQrData data) {
		this.data = data;
	}      
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	@Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class StaticQrData {
		private String staticQrCodeId;
        private String merchantId;
        private String storeId;
        private String terminalId;
        private String orderId;
        private String message;
        private String amountRestrictionType;
        private String sourceType;
        private String state;
        @JsonProperty("sqrIntend") 
        private String sqrIntend;
        private long activeTill;
		public String getStaticQrCodeId() {
			return staticQrCodeId;
		}
		public void setStaticQrCodeId(String staticQrCodeId) {
			this.staticQrCodeId = staticQrCodeId;
		}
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
		public String getTerminalId() {
			return terminalId;
		}
		public void setTerminalId(String terminalId) {
			this.terminalId = terminalId;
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
		public String getSourceType() {
			return sourceType;
		}
		public void setSourceType(String sourceType) {
			this.sourceType = sourceType;
		}
		public String getState() {
			return state;
		}
		public void setState(String state) {
			this.state = state;
		}
		
		public String getSqrIntend() {
			return sqrIntend;
		}
		public void setSqrIntend(String sqrIntend) {
			this.sqrIntend = sqrIntend;
		}
		public long getActiveTill() {
			return activeTill;
		}
		public void setActiveTill(long activeTill) {
			this.activeTill = activeTill;
		}
    }
    
    

}
