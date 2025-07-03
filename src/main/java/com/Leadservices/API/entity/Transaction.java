package com.Leadservices.API.entity;

import java.time.LocalDateTime;
import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "transaction")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @ManyToOne
    @JoinColumn(name = "userid", referencedColumnName = "userid", nullable = false)
    private UserMasterEntity userMasterEntity;

    @Column(name = "tran_amount")
    private Double tranAmount;

    @Column(name = "tran_status")
    private String tranStatus;

    @Column(name = "tran_type")
    private String tranType;

    @Column(name = "transaction_on")
    private Date transactionOn;

    @Column(name = "bc_agent_id")
    private Long bcAgentId;
    
    //CMS
    @ManyToOne
    @JoinColumn(name = "partner_id")
    private Partner partner;
    
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
    
    private String remarks;
    private String status;
    private String otp;
    private LocalDateTime otpExpiry;
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and Setters
    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public UserMasterEntity getUserMasterEntity() {
        return userMasterEntity;
    }

    public void setUserMasterEntity(UserMasterEntity userMasterEntity) {
        this.userMasterEntity = userMasterEntity;
    }

    public Double getTranAmount() {
        return tranAmount;
    }

    public void setTranAmount(Double tranAmount) {
        this.tranAmount = tranAmount;
    }

    public String getTranStatus() {
        return tranStatus;
    }

    public void setTranStatus(String tranStatus) {
        this.tranStatus = tranStatus;
    }

    public String getTranType() {
        return tranType;
    }

    public void setTranType(String tranType) {
        this.tranType = tranType;
    }

    public Date getTransactionOn() {
        return transactionOn;
    }

    public void setTransactionOn(Date transactionOn) {
        this.transactionOn = transactionOn;
    }

    public Long getBcAgentId() {
        return bcAgentId;
    }

    public void setBcAgentId(Long bcAgentId) {
        this.bcAgentId = bcAgentId;
    }

    public Partner getPartner() {
        return partner;
    }

    public void setPartner(Partner partner) {
        this.partner = partner;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public LocalDateTime getOtpExpiry() {
        return otpExpiry;
    }

    public void setOtpExpiry(LocalDateTime otpExpiry) {
        this.otpExpiry = otpExpiry;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}