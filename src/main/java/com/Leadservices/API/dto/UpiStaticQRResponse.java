package com.Leadservices.API.dto;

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
		
		private String sqrIntend;
	    private String staticQrCodeId;
	    private String sourceType;
	    private String state;
		public String getSqrIntend() {
			return sqrIntend;
		}
		public void setSqrIntend(String sqrIntend) {
			this.sqrIntend = sqrIntend;
		}
		public String getStaticQrCodeId() {
			return staticQrCodeId;
		}
		public void setStaticQrCodeId(String staticQrCodeId) {
			this.staticQrCodeId = staticQrCodeId;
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
	    
	    
	    
	}
}
