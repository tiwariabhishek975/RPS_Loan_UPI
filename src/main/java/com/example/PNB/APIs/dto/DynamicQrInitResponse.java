package com.example.PNB.APIs.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DynamicQrInitResponse {
	private boolean success;
    private String code;
    private String message;
    private Data data;
    
    
    
    /*public DynamicQrInitResponse(boolean success, String code, String message, Data data) {
		super();
		this.success = success;
		this.code = code;
		this.message = message;
		this.data = data;
	}*/



    //@Data
    @NoArgsConstructor
    public static class Data {
        private String merchantId;
        private String tranxId;
        private Long amount;
        private String qrString;
		public String getMerchantId() {
			return merchantId;
		}
		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}
		public String getTranxId() {
			return tranxId;
		}
		public void setTranxId(String tranxId) {
			this.tranxId = tranxId;
		}
		public Long getAmount() {
			return amount;
		}
		public void setAmount(Long amount) {
			this.amount = amount;
		}
		public String getQrString() {
			return qrString;
		}
		public void setQrString(String qrString) {
			this.qrString = qrString;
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
