package com.example.PNB.APIs.dto;

import java.util.Date;

public class TransactionFilterResponse {
    private Long transactionId;
    private Long userId;
    private String userName;
    private int userType;
    private Double tranAmount;
    private String tranStatus;
    private String tranType;
    private Date transactionOn;
    private Long bcAgentId;

    public TransactionFilterResponse(Long transactionId, Long userId, String userName, int userType,
                                     Double tranAmount, String tranStatus, String tranType, Date transactionOn,
                                     Long bcAgentId) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.userName = userName;
        this.userType = userType;
        this.tranAmount = tranAmount;
        this.tranStatus = tranStatus;
        this.tranType = tranType;
        this.transactionOn = transactionOn;
        this.bcAgentId = bcAgentId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public int getUserType() {
        return userType;
    }

    public Double getTranAmount() {
        return tranAmount;
    }

    public String getTranStatus() {
        return tranStatus;
    }

    public String getTranType() {
        return tranType;
    }

    public Date getTransactionOn() {
        return transactionOn;
    }

    public Long getBcAgentId() {
        return bcAgentId;
    }
}

//chnage
