package com.example.PNB.APIs.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
//@AllArgsConstructor
@NoArgsConstructor
public class DisplayDynamicQrResponse {
    private boolean success;
    private String code;
    private String message;
    private Data data;
    
    
    public DisplayDynamicQrResponse(boolean success, String code, String message, Data data) {
		super();
		this.success = success;
		this.code = code;
		this.message = message;
		this.data = data;
	}


	@AllArgsConstructor
    @NoArgsConstructor
    public static class Data {
        private String qrString;
        private String dynamicQr;
        private String merchantId;
        private String mobilenumber;
        private Integer userId;
        private String storeId;
		public String getQrString() {
			return qrString;
		}
		public void setQrString(String qrString) {
			this.qrString = qrString;
		}
		public String getDynamicQr() {
			return dynamicQr;
		}
		public void setDynamicQr(String dynamicQr) {
			this.dynamicQr = dynamicQr;
		}
		public String getMerchantId() {
			return merchantId;
		}
		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}
		public String getMobilenumber() {
			return mobilenumber;
		}
		public void setMobilenumber(String mobilenumber) {
			this.mobilenumber = mobilenumber;
		}
		public Integer getUserId() {
			return userId;
		}
		public void setUserId(Integer userId) {
			this.userId = userId;
		}
		public String getStoreId() {
			return storeId;
		}
		public void setStoreId(String storeId) {
			this.storeId = storeId;
		}
        
        
        
    }


	public boolean isSuccess() {
		return success;
	}


	public void setSuccess(boolean success) {
		this.success = success;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}


	public Data getData() {
		return data;
	}


	public void setData(Data data) {
		this.data = data;
	}
    
}