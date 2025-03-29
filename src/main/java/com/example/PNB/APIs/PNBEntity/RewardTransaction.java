package com.example.PNB.APIs.PNBEntity;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import com.example.PNB.APIs.PNBEntity.Product;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.vladmihalcea.hibernate.type.json.JsonBinaryType;

@Entity
@Table(name = "reward_transaction")
@TypeDef(name = "jsonb", typeClass = JsonBinaryType.class)
public class RewardTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reward_tran_id")
    private Long rewardTranId;

    @ManyToOne
    @JoinColumn(name = "userid", referencedColumnName = "userid", nullable = false)
    private UserMasterEntity userMasterEntity;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "transaction_id", nullable = false)
    private Long transactionId; // Directly store transaction ID (no JPA relationship)

    @Column(name = "tran_amount", nullable = false)
    private Double tranAmount;

    @Column(name = "total_reward", nullable = false)
    private Double totalReward;

    @Column(name = "distribution", nullable = false, columnDefinition = "jsonb")
    @Type(type = "jsonb")
    private String distributionJson;

    @Column(name = "created_at", updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "zone_id")
    private Integer zoneId;

    @Column(name = "hierarchy_id")
    private Integer hierarchyId;

    @Column(name = "reward_amount")
    private Double rewardAmount;

	public Long getRewardTranId() {
		return rewardTranId;
	}

	public void setRewardTranId(Long rewardTranId) {
		this.rewardTranId = rewardTranId;
	}

	public UserMasterEntity getUserMasterEntity() {
		return userMasterEntity;
	}

	public void setUserMasterEntity(UserMasterEntity userMasterEntity) {
		this.userMasterEntity = userMasterEntity;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Long getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Long transactionId) {
		this.transactionId = transactionId;
	}

	public Double getTranAmount() {
		return tranAmount;
	}

	public void setTranAmount(Double tranAmount) {
		this.tranAmount = tranAmount;
	}

	public Double getTotalReward() {
		return totalReward;
	}

	public void setTotalReward(Double totalReward) {
		this.totalReward = totalReward;
	}

	public String getDistributionJson() {
		return distributionJson;
	}

	public void setDistributionJson(String distributionJson) {
		this.distributionJson = distributionJson;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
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

	public Double getRewardAmount() {
		return rewardAmount;
	}

	public void setRewardAmount(Double rewardAmount) {
		this.rewardAmount = rewardAmount;
	}

	//
    // Getters and Setters (omitted for brevity)
	
    
}
