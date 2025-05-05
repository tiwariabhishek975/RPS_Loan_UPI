package com.example.PNB.APIs.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
//@AllArgsConstructor
public class UpiStatusCheckResponse {
    private boolean success;
    private String code;
    private String message;
    private StatusData data;
   
	public UpiStatusCheckResponse(boolean success, String code, String message, StatusData data) {
		super();
		this.success = success;
		this.code = code;
		this.message = message;
		this.data = data;
	}

	@Data
    //@NoArgsConstructor
    @AllArgsConstructor
    public static class StatusData {
        private String transactionId;
        private String merchantId;
        private String providerReferenceId;
        private BigDecimal amount;
        private String paymentState;
        private String payResponseCode;
        private String merchantOrderId;
        private String utr;
        private String waitTimeMessage;
        private TransactionContext transactionContext;
        
        public StatusData() {} // Required default constructor

		public StatusData(String transactionId, String merchantId, String providerReferenceId, BigDecimal amount,
				String paymentState, String payResponseCode, String merchantOrderId, String utr, String waitTimeMessage,
				TransactionContext transactionContext) {
			super();
			this.transactionId = transactionId;
			this.merchantId = merchantId;
			this.providerReferenceId = providerReferenceId;
			this.amount = amount;
			this.paymentState = paymentState;
			this.payResponseCode = payResponseCode;
			this.merchantOrderId = merchantOrderId;
			this.utr = utr;
			this.waitTimeMessage = waitTimeMessage;
			this.transactionContext = transactionContext;
		}
		public String getTransactionId() {
			return transactionId;
		}
		public void setTransactionId(String transactionId) {
			this.transactionId = transactionId;
		}
		public String getMerchantId() {
			return merchantId;
		}
		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}
		public String getProviderReferenceId() {
			return providerReferenceId;
		}
		public void setProviderReferenceId(String providerReferenceId) {
			this.providerReferenceId = providerReferenceId;
		}
		public BigDecimal getAmount() {
			return amount;
		}
		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}
		public String getPaymentState() {
			return paymentState;
		}
		public void setPaymentState(String paymentState) {
			this.paymentState = paymentState;
		}
		public String getPayResponseCode() {
			return payResponseCode;
		}
		public void setPayResponseCode(String payResponseCode) {
			this.payResponseCode = payResponseCode;
		}
		public String getMerchantOrderId() {
			return merchantOrderId;
		}
		public void setMerchantOrderId(String merchantOrderId) {
			this.merchantOrderId = merchantOrderId;
		}
		public String getUtr() {
			return utr;
		}
		public void setUtr(String utr) {
			this.utr = utr;
		}
		public String getWaitTimeMessage() {
			return waitTimeMessage;
		}
		public void setWaitTimeMessage(String waitTimeMessage) {
			this.waitTimeMessage = waitTimeMessage;
		}
		public TransactionContext getTransactionContext() {
			return transactionContext;
		}
		public void setTransactionContext(TransactionContext transactionContext) {
			this.transactionContext = transactionContext;
		}
        
        
        
    }

    @Data
    @NoArgsConstructor
    //@AllArgsConstructor
    public static class TransactionContext {
        private String storeId;
        private String terminalId;
        
        
		public TransactionContext(String storeId, String terminalId) {
			super();
			this.storeId = storeId;
			this.terminalId = terminalId;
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

	public StatusData getData() {
		return data;
	}

	public void setData(StatusData data) {
		this.data = data;
	}
    
    
    
    
}


