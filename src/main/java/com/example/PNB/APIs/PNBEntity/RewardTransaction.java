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

    @ManyToOne
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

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

    // Getters and Setters (unchanged, ensure no annotations on getters for distributionJson)
    public String getDistributionJson() {
        return distributionJson;
    }

    public void setDistributionJson(String distributionJson) {
        this.distributionJson = distributionJson;
    }

	public Long getRewardTranId() {
		return rewardTranId;
	}

	public void setRewardTranId(Long rewardTranId) {
		this.rewardTranId = rewardTranId;
	}

	//public UserMaster getUser() {
		//return user;
	//}

	//public void setUser(UserMaster user) {
		//this.user = user;
	//}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	//public Transaction getTransaction() {
		//return transaction;
	//}

	//public void setTransaction(Transaction transaction) {
		//this.transaction = transaction;
	//}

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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	

	public UserMasterEntity getUserMasterEntity() {
		return userMasterEntity;
	}

	public void setUserMasterEntity(UserMasterEntity userMasterEntity) {
		this.userMasterEntity = userMasterEntity;
	}

	public Transaction getTransaction() {
		return transaction;
	}

	public void setTransaction(Transaction transaction) {
		this.transaction = transaction;
	}

    // ... other getters and setters
	
    
}
