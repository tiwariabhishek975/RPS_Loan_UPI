package com.Leadservices.API.dto;

import java.time.LocalDate;
import java.util.List;

public class UpiReportResponse {

    private Long userId;
    private String reportType;
    private LocalDate reportDate;
    private Long totalMerchantsOnboarded;
    private Long totalTransactions;
    private Long totalTransactionAmount;
    private List<MerchantTransactionDetail> merchantTransactionDetails;

    public static class MerchantTransactionDetail {
        private String merchantId;
        private String storeId;
        private Long totalTransactions;
        private Long totalAmount;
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
		public Long getTotalTransactions() {
			return totalTransactions;
		}
		public void setTotalTransactions(Long totalTransactions) {
			this.totalTransactions = totalTransactions;
		}
		public Long getTotalAmount() {
			return totalAmount;
		}
		public void setTotalAmount(Long totalAmount) {
			this.totalAmount = totalAmount;
		}

        
    }

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public LocalDate getReportDate() {
		return reportDate;
	}

	public void setReportDate(LocalDate reportDate) {
		this.reportDate = reportDate;
	}

	public Long getTotalMerchantsOnboarded() {
		return totalMerchantsOnboarded;
	}

	public void setTotalMerchantsOnboarded(Long totalMerchantsOnboarded) {
		this.totalMerchantsOnboarded = totalMerchantsOnboarded;
	}

	public Long getTotalTransactions() {
		return totalTransactions;
	}

	public void setTotalTransactions(Long totalTransactions) {
		this.totalTransactions = totalTransactions;
	}

	public Long getTotalTransactionAmount() {
		return totalTransactionAmount;
	}

	public void setTotalTransactionAmount(Long totalTransactionAmount) {
		this.totalTransactionAmount = totalTransactionAmount;
	}

	public List<MerchantTransactionDetail> getMerchantTransactionDetails() {
		return merchantTransactionDetails;
	}

	public void setMerchantTransactionDetails(List<MerchantTransactionDetail> merchantTransactionDetails) {
		this.merchantTransactionDetails = merchantTransactionDetails;
	}

    // Getters and Setters
}