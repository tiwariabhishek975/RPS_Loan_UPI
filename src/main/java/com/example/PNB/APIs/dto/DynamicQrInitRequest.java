package com.example.PNB.APIs.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class DynamicQrInitRequest {
    private String merchantId;
    private String tranxId;
    private String merchantOrderId;
    private Long amount;
    private String storeId;
    private String terminalId;
    private Long expiresIn;
    private GstBreakup gstBreakup;
    private InvoiceDetails invoiceDetails;
    private String message;
    private Integer userId;

    @Data
    public static class GstBreakup {
    	private Long gst;
        private Long cgst;
        private Long sgst;
        private Long igst;
        private Long gstIncentive;
        private Double gstPercentage;
		public Long getGst() {
			return gst;
		}
		public void setGst(Long gst) {
			this.gst = gst;
		}
		public Long getCgst() {
			return cgst;
		}
		public void setCgst(Long cgst) {
			this.cgst = cgst;
		}
		public Long getSgst() {
			return sgst;
		}
		public void setSgst(Long sgst) {
			this.sgst = sgst;
		}
		public Long getIgst() {
			return igst;
		}
		public void setIgst(Long igst) {
			this.igst = igst;
		}
		public Long getGstIncentive() {
			return gstIncentive;
		}
		public void setGstIncentive(Long gstIncentive) {
			this.gstIncentive = gstIncentive;
		}
		public Double getGstPercentage() {
			return gstPercentage;
		}
		public void setGstPercentage(Double gstPercentage) {
			this.gstPercentage = gstPercentage;
		}
		
        
    }

    @Data
    public static class InvoiceDetails {
    	private String invoiceNumber;
    	@JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate invoiceDate;
        private String invoiceName;
		public String getInvoiceNumber() {
			return invoiceNumber;
		}
		public void setInvoiceNumber(String invoiceNumber) {
			this.invoiceNumber = invoiceNumber;
		}
		
		public LocalDate getInvoiceDate() {
			return invoiceDate;
		}
		public void setInvoiceDate(LocalDate invoiceDate) {
			this.invoiceDate = invoiceDate;
		}
		public String getInvoiceName() {
			return invoiceName;
		}
		public void setInvoiceName(String invoiceName) {
			this.invoiceName = invoiceName;
		}
        
        
    }

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getMerchantOrderId() {
		return merchantOrderId;
	}

	public void setMerchantOrderId(String merchantOrderId) {
		this.merchantOrderId = merchantOrderId;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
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

	public Long getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(Long expiresIn) {
		this.expiresIn = expiresIn;
	}

	public GstBreakup getGstBreakup() {
		return gstBreakup;
	}

	public void setGstBreakup(GstBreakup gstBreakup) {
		this.gstBreakup = gstBreakup;
	}

	public InvoiceDetails getInvoiceDetails() {
		return invoiceDetails;
	}

	public void setInvoiceDetails(InvoiceDetails invoiceDetails) {
		this.invoiceDetails = invoiceDetails;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getTranxId() {
		return tranxId;
	}

	public void setTranxId(String tranxId) {
		this.tranxId = tranxId;
	}
	
    
    
}