package com.example.PNB.APIs.PNBEntity;

import java.io.Serializable;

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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "upi_merchent_regi_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpiMerchantRegEntity implements Serializable { 
	
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mobilenumber", referencedColumnName = "mobilenumber", nullable = false)
    private UserMasterEntity mobilenumber;
    
    @Column(name = "userid", unique = true, nullable = false)
    private Long userid;

    @Column(name = "email_id", nullable = false)
    private String emailId;
    
    @Column(name = "user_name", nullable = false)
    private String userName;
    
    @Column(name = "merchant_first_name", nullable = false)
    private String merchantFirstName;
    
    @Column(name = "merchant_last_name", nullable = false)
    private String merchantLastName;
    
    @Column(name = "kyc_status", nullable = false)
    private String kycStatus;
    
    @Column(name = "merchant_id")
	private String merchantId;
    
    @Column(name = "registration_date", nullable = false)
    private LocalDate regestrationDate;
    
    @Column(name = "merchent_status", nullable = false)
    private String merchentStatus;
    
    @Column(name = "upi_type", nullable = false)
    private String upiType;
    
    @Column(name = "virtual_id")
    private String virtualId;
    
    @Column(name = "upi_virtual_id")
    private String upiVirtualId;
    
    @Column(name = "amount_restriction_type")
    private String amountRestrictionType;
    
    @Column(name = "store_id", nullable = false)
    private String storeId;
    
    @Column(name = "terminal_id", nullable = false)
    private String terminalId;
    
    @Column(name = "active_end_date", nullable = false)
    private LocalDate activeEndDate;
    
    @Column(name = "account_type", nullable = false)
    private String accountType;
    
    @Column(name = "account_no", nullable = false)
    private String accountNo;
    
    @Column(name = "ifsc_code", nullable = false)
    private String ifscCode;

    @Column(name = "timestamp")
    private LocalDateTime timestamp;

    @Column(name = "status")
    private String status;
    
    @Column(name = "static_qr_code_id")  
    private String staticQrCodeId;

    @Column(name = "sqr_intent")         
    private String sqrIntent;
    
    @Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;
	
	@Column(name = "order_id")
	private String orderId;

	@Column(name = "qr_message")
	private String qrMessage;

	@Column(name = "source_type")
	private String sourceType;

	@Column(name = "qr_state")
	private String state;

	@Column(name = "active_till")
	private Long activeTill;

    
    
    
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	

	public String getQrMessage() {
		return qrMessage;
	}

	public void setQrMessage(String qrMessage) {
		this.qrMessage = qrMessage;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public Long getActiveTill() {
		return activeTill;
	}

	public void setActiveTill(Long activeTill) {
		this.activeTill = activeTill;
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

	public String getStaticQrCodeId() {
		return staticQrCodeId;
	}

	public void setStaticQrCodeId(String staticQrCodeId) {
		this.staticQrCodeId = staticQrCodeId;
	}

	public String getSqrIntent() {
		return sqrIntent;
	}

	public void setSqrIntent(String sqrIntent) {
		this.sqrIntent = sqrIntent;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UserMasterEntity getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(UserMasterEntity mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getMerchantFirstName() {
		return merchantFirstName;
	}

	public void setMerchantFirstName(String merchantFirstName) {
		this.merchantFirstName = merchantFirstName;
	}

	public String getMerchantLastName() {
		return merchantLastName;
	}

	public void setMerchantLastName(String merchantLastName) {
		this.merchantLastName = merchantLastName;
	}

	public String getKycStatus() {
		return kycStatus;
	}

	public void setKycStatus(String kycStatus) {
		this.kycStatus = kycStatus;
	}

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public LocalDate getRegestrationDate() {
		return regestrationDate;
	}

	public void setRegestrationDate(LocalDate regestrationDate) {
		this.regestrationDate = regestrationDate;
	}

	public String getMerchentStatus() {
		return merchentStatus;
	}

	public void setMerchentStatus(String merchentStatus) {
		this.merchentStatus = merchentStatus;
	}

	public String getUpiType() {
		return upiType;
	}

	public void setUpiType(String upiType) {
		this.upiType = upiType;
	}

	public String getVirtualId() {
		return virtualId;
	}

	public void setVirtualId(String virtualId) {
		this.virtualId = virtualId;
	}

	public String getUpiVirtualId() {
		return upiVirtualId;
	}

	public void setUpiVirtualId(String upiVirtualId) {
		this.upiVirtualId = upiVirtualId;
	}

	

	public String getAmountRestrictionType() {
		return amountRestrictionType;
	}

	public void setAmountRestrictionType(String amountRestrictionType) {
		this.amountRestrictionType = amountRestrictionType;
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

	public LocalDate getActiveEndDate() {
		return activeEndDate;
	}

	public void setActiveEndDate(LocalDate activeEndDate) {
		this.activeEndDate = activeEndDate;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
   
	
}