package com.example.PNB.APIs.dto;

import java.util.List;

import lombok.Data;

@Data
public class UpiCallbackDecodedData {
    private boolean success;
    private String code;
    private String message;
    private CallbackData data;

    @Data
    public static class CallbackData {
        private String transactionId;
        private String merchantId;
        private String providerReferenceId;
        private Long amount;
        private String paymentState;
        private String payResponseCode;
        private List<PaymentMode> paymentModes;
        private TransactionContext transactionContext;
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
		public Long getAmount() {
			return amount;
		}
		public void setAmount(Long amount) {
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
		public List<PaymentMode> getPaymentModes() {
			return paymentModes;
		}
		public void setPaymentModes(List<PaymentMode> paymentModes) {
			this.paymentModes = paymentModes;
		}
		public TransactionContext getTransactionContext() {
			return transactionContext;
		}
		public void setTransactionContext(TransactionContext transactionContext) {
			this.transactionContext = transactionContext;
		}
        
        
        
    }

    @Data
    public static class PaymentMode {
        private String mode;
        private Long amount;
        private String utr;
		public String getMode() {
			return mode;
		}
		public void setMode(String mode) {
			this.mode = mode;
		}
		public Long getAmount() {
			return amount;
		}
		public void setAmount(Long amount) {
			this.amount = amount;
		}
		public String getUtr() {
			return utr;
		}
		public void setUtr(String utr) {
			this.utr = utr;
		}
        
        
    }

    @Data
    public static class TransactionContext {
        private String storeId;
        private String terminalId;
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

	public CallbackData getData() {
		return data;
	}

	public void setData(CallbackData data) {
		this.data = data;
	}
    
    
}
