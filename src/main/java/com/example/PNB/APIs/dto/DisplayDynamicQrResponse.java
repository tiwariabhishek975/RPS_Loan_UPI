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
    private String status;
    
    
    

	public DisplayDynamicQrResponse(boolean success, String code, String message, Data data, String status) {
		super();
		this.success = success;
		this.code = code;
		this.message = message;
		this.data = data;
		this.status = status;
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
        private Long amount;
        private String invoiceNumber;
        private int expiresIn; 
        private String status;
        
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getInvoiceNumber() {
			return invoiceNumber;
		}
		public void setInvoiceNumber(String invoiceNumber) {
			this.invoiceNumber = invoiceNumber;
		}
		public Long getAmount() {
			return amount;
		}
		public void setAmount(Long amount) {
			this.amount = amount;
		}
		public int getExpiresIn() {
			return expiresIn;
		}
		public void setExpiresIn(int expiresIn) {
			this.expiresIn = expiresIn;
		}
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


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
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