package com.example.PNB.APIs.PNBEntity;

import java.math.BigDecimal;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
@Entity
@Table(name = "loan_tabledata")
public class PNBLoantableEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private Long bankId;
    private Long customerId;
    private Boolean pri_customer;
    private Boolean sec_customer;
    private String statusOfLoan;

    private BigDecimal sanctionedAmount;
    private BigDecimal requestedAmount;
    private BigDecimal disbursedAmount;

    private Long insuranceId;
    private String insuranceProviderDetails;
    private BigDecimal insuranceAmount;

    @Lob
    private byte[] sanctionedDocumentsImage;

	public Long getLoanId() {
		return loanId;
	}

	public void setLoanId(Long loanId) {
		this.loanId = loanId;
	}

	public Long getBankId() {
		return bankId;
	}

	public void setBankId(Long bankId) {
		this.bankId = bankId;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	
	public Boolean getPri_customer() {
		return pri_customer;
	}

	public void setPri_customer(Boolean pri_customer) {
		this.pri_customer = pri_customer;
	}

	public Boolean getSec_customer() {
		return sec_customer;
	}

	public void setSec_customer(Boolean sec_customer) {
		this.sec_customer = sec_customer;
	}

	public String getStatusOfLoan() {
		return statusOfLoan;
	}

	public void setStatusOfLoan(String statusOfLoan) {
		this.statusOfLoan = statusOfLoan;
	}

	public BigDecimal getSanctionedAmount() {
		return sanctionedAmount;
	}

	public void setSanctionedAmount(BigDecimal sanctionedAmount) {
		this.sanctionedAmount = sanctionedAmount;
	}

	public BigDecimal getRequestedAmount() {
		return requestedAmount;
	}

	public void setRequestedAmount(BigDecimal requestedAmount) {
		this.requestedAmount = requestedAmount;
	}

	public BigDecimal getDisbursedAmount() {
		return disbursedAmount;
	}

	public void setDisbursedAmount(BigDecimal disbursedAmount) {
		this.disbursedAmount = disbursedAmount;
	}

	public Long getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}

	public String getInsuranceProviderDetails() {
		return insuranceProviderDetails;
	}

	public void setInsuranceProviderDetails(String insuranceProviderDetails) {
		this.insuranceProviderDetails = insuranceProviderDetails;
	}

	public BigDecimal getInsuranceAmount() {
		return insuranceAmount;
	}

	public void setInsuranceAmount(BigDecimal insuranceAmount) {
		this.insuranceAmount = insuranceAmount;
	}

	public byte[] getSanctionedDocumentsImage() {
		return sanctionedDocumentsImage;
	}

	public void setSanctionedDocumentsImage(byte[] sanctionedDocumentsImage) {
		this.sanctionedDocumentsImage = sanctionedDocumentsImage;
	}

	

    
    
    

}
