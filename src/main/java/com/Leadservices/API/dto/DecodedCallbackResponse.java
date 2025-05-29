package com.Leadservices.API.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecodedCallbackResponse {
	
    private boolean success;
    private String code;
    private String message;
    private CallbackData data;
  @Data
  @NoArgsConstructor
  @JsonInclude(JsonInclude.Include.NON_NULL)
  public static class CallbackData {
		private String tranxId;
        private String merchantId;
        private String providerReferenceId;
        private Long amount;
        private String paymentState;
        private String payResponseCode;
        private List<PaymentMode> paymentModes;
        private TransactionContext transactionContext;
        private String merchantOrderId;
		
		
		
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
		public String getMerchantOrderId() {
			return merchantOrderId;
		}
		public void setMerchantOrderId(String merchantOrderId) {
			this.merchantOrderId = merchantOrderId;
		}        
    }

    @Data
    @NoArgsConstructor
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
    @NoArgsConstructor
    public static class TransactionContext {
       // private String qrCodeId;
    	private String qrString;
        private String storeId;
        private String terminalId;
        private String merchantOrderId;
        
		public String getMerchantOrderId() {
			return merchantOrderId;
		}
		public void setMerchantOrderId(String merchantOrderId) {
			this.merchantOrderId = merchantOrderId;
		}
		
		public String getQrString() {
			return qrString;
		}
		public void setQrString(String qrString) {
			this.qrString = qrString;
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

	public CallbackData getData() {
		return data;
	}

	public void setData(CallbackData data) {
		this.data = data;
	}   
}
