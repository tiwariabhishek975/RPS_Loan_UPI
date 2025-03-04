package com.example.PNB.APIs.PNBEntity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import javax.persistence.*;

import com.example.PNB.APIs.PNBEntity.UserMasterEntity;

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
    
    // Added new entities
    
    @Column(name = "zone_id")
    private Integer zoneId;

    @Column(name = "hierarchy_id")
    private Integer hierarchyId;

    @Column(name = "product_id")
    private Long productId;
    
    @Column(name = "reward_amount")
    private Double rewardAmount;
    
    // new entities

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

	public Integer getZoneId() {
		return zoneId;
	}

	public void setZoneId(Integer zoneId) {
		this.zoneId = zoneId;
	}

	public Integer getHierarchyId() {
		return hierarchyId;
	}

	public void setHierarchyId(Integer hierarchyId) {
		this.hierarchyId = hierarchyId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Double getRewardAmount() {
		return rewardAmount;
	}

	public void setRewardAmount(Double rewardAmount) {
		this.rewardAmount = rewardAmount;
	}   
    
}
