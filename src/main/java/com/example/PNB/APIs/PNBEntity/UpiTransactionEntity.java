package com.example.PNB.APIs.PNBEntity;

import java.time.LocalDate;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "upi_transaction_table")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UpiTransactionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	//@NotNull
	@Column(name = "tranx_id", unique = true)
	private String tranxId;

	@Column(name = "userid")
	private Integer userid;

	@Column(name = "merchant_id")
	private String merchantId;

	@Column(name = "mobilenumber", insertable = false, updatable = false)
	private String mobilenumber;

	@ManyToOne
	@JoinColumn(name = "store_id", referencedColumnName = "store_id", insertable = false, updatable = false)
	private UpiMerchantRegEntity merchant;

	
	@Column(name = "amount")
	private Long amount;

	@Column(name = "qr_type")
	private String qrType;

	@Column(name = "status")
	private String status;

	@Column(name = "txn_ref_id")
	private String txnRefId;

	@Column(name = "merchent_order_id")
	private String merchentOrderId;

	@Column(name = "store_id", insertable = false, updatable = false)
	private String storeId;

	@Column(name = "terminal_id")
	private String terminalId;

	@Column(name = "sqr_intend")
	private String sqrIntend;

	@Column(name = "static_qr")
	private String staticQr;

	@Column(name = "order_id")
	private String orderId;

	@Column(name = "invoice_no")
	private String invoiceNumber;

	@Column(name = "invoice_date")
	private LocalDate invoiceDate;

	@Column(name = "invoice_name")
	private String invoiceName;

	//@NotNull
	@Column(name = "amount_restriction_type")
	private String amountRestrictionType;

	@Column(name = "message", columnDefinition = "TEXT")
	private String message;

	//@NotNull
	@Column(name = "gst")
	private Long gst;

	//@NotNull
	@Column(name = "cgst")
	private Long cgst;

	@Column(name = "cess")
	private Long cess;

	//@NotNull
	@Column(name = "s_gst")
	private Long sgst;

	//@NotNull
	@Column(name = "i_gst")
	private Long igst;

	//@NotNull
	@Column(name = "gst_incentive")
	private Long gstIncentive;

	@Column(name = "utr")
	private String utr;

	@Column(name = "gst_percentage")
	private Double gstPercentage;

	@Column(name = "dynamic_qr")
	private String dynamicQr;

	@Column(name = "payment_status")
	private String paymentStatus;

	@Column(name = "payment_response_code")
	private String paymentResponseCode;

	@Column(name = "payment_mode")
	private String paymentMode;

	@Column(name = "payment_mode_amount")
	private String paymentModeAmount;

	@Column(name = "payment_ref_id")
	private String paymentRefId;

	@Column(name = "payment_code_status")
	private String paymentCodeStatus;

	@Column(name = "refund_status")
	private String refundStatus;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@Column(name = "provider_reference_id")
	private String providerReferenceId;

	@Column(name = "sub_merchant_id")
	private String subMerchentId;

	@Column(name = "qr_codeid")
	private String qrCodeId;
	
	@Column(name = "static_qr_code_id")  
    private String staticQrCodeId;
	
	@Column(name = "qr_string")
	private String qrString;
	
	

	public String getQrString() {
		return qrString;
	}

	public void setQrString(String qrString) {
		this.qrString = qrString;
	}

	public String getStaticQrCodeId() {
		return staticQrCodeId;
	}

	public void setStaticQrCodeId(String staticQrCodeId) {
		this.staticQrCodeId = staticQrCodeId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTranxId() {
		return tranxId;
	}

	public void setTranxId(String tranxId) {
		this.tranxId = tranxId;
	}

	public Integer getUserid() {
		return userid;
	}

	public void setUserid(Integer userid) {
		this.userid = userid;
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

	public UpiMerchantRegEntity getMerchant() {
		return merchant;
	}

	public void setMerchant(UpiMerchantRegEntity merchant) {
		this.merchant = merchant;
	}

	public Long getAmount() {
		return amount;
	}

	public void setAmount(Long amount) {
		this.amount = amount;
	}

	public String getQrType() {
		return qrType;
	}

	public void setQrType(String qrType) {
		this.qrType = qrType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTxnRefId() {
		return txnRefId;
	}

	public void setTxnRefId(String txnRefId) {
		this.txnRefId = txnRefId;
	}

	public String getMerchentOrderId() {
		return merchentOrderId;
	}

	public void setMerchentOrderId(String merchentOrderId) {
		this.merchentOrderId = merchentOrderId;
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

	public String getSqrIntend() {
		return sqrIntend;
	}

	public void setSqrIntend(String sqrIntend) {
		this.sqrIntend = sqrIntend;
	}

	public String getStaticQr() {
		return staticQr;
	}

	public void setStaticQr(String staticQr) {
		this.staticQr = staticQr;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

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

	public String getAmountRestrictionType() {
		return amountRestrictionType;
	}

	public void setAmountRestrictionType(String amountRestrictionType) {
		this.amountRestrictionType = amountRestrictionType;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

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

	public Long getCess() {
		return cess;
	}

	public void setCess(Long cess) {
		this.cess = cess;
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

	public String getUtr() {
		return utr;
	}

	public void setUtr(String utr) {
		this.utr = utr;
	}

	public Double getGstPercentage() {
		return gstPercentage;
	}

	public void setGstPercentage(Double gstPercentage) {
		this.gstPercentage = gstPercentage;
	}

	public String getDynamicQr() {
		return dynamicQr;
	}

	public void setDynamicQr(String dynamicQr) {
		this.dynamicQr = dynamicQr;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getPaymentResponseCode() {
		return paymentResponseCode;
	}

	public void setPaymentResponseCode(String paymentResponseCode) {
		this.paymentResponseCode = paymentResponseCode;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getPaymentModeAmount() {
		return paymentModeAmount;
	}

	public void setPaymentModeAmount(String paymentModeAmount) {
		this.paymentModeAmount = paymentModeAmount;
	}

	public String getPaymentRefId() {
		return paymentRefId;
	}

	public void setPaymentRefId(String paymentRefId) {
		this.paymentRefId = paymentRefId;
	}

	public String getPaymentCodeStatus() {
		return paymentCodeStatus;
	}

	public void setPaymentCodeStatus(String paymentCodeStatus) {
		this.paymentCodeStatus = paymentCodeStatus;
	}

	public String getRefundStatus() {
		return refundStatus;
	}

	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getProviderReferenceId() {
		return providerReferenceId;
	}

	public void setProviderReferenceId(String providerReferenceId) {
		this.providerReferenceId = providerReferenceId;
	}

	public String getSubMerchentId() {
		return subMerchentId;
	}

	public void setSubMerchentId(String subMerchentId) {
		this.subMerchentId = subMerchentId;
	}

	public String getQrCodeId() {
		return qrCodeId;
	}

	public void setQrCodeId(String qrCodeId) {
		this.qrCodeId = qrCodeId;
	}
	
	
}
