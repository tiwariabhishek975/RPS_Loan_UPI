package com.example.PNB.APIs.PNBEntity;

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

    public Long getTransactionId() {
        return transactionId;
    }

    public UserMasterEntity getUserMasterEntity() {
        return userMasterEntity;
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
