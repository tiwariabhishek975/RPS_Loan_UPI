package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.example.PNB.APIs.PNBEntity.Product;
import com.example.PNB.APIs.PNBEntity.TxnRange;
import com.example.PNB.APIs.PNBEntity.ZoneRewardId;

@Entity
@Table(name = "zone_reward")
@IdClass(ZoneRewardId.class)
public class ZoneReward {
    @Id
    @Column(name = "zone_id")
    private Integer zoneId;
    
    @Id
    @Column(name = "hierarchy_id")
    private Integer hierarchyId;
    
    @Id
    @Column(name = "txn_type")
    private Integer txnType;
    
    @ManyToOne
    @JoinColumn(name = "txn_range_id", nullable = false)
    private TxnRange txnRange;
    
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Getters/Setters
    public Integer getZoneId() { return zoneId; }
    public Integer getHierarchyId() { return hierarchyId; }
    public Integer getTxnType() { return txnType; }
    public Product getProduct() { return product; }
    public void setZoneId(Integer id) { this.zoneId = id; }
    public void setHierarchyId(Integer id) { this.hierarchyId = id; }
    public void setTxnType(Integer type) { this.txnType = type; }
    public void setProduct(Product p) { this.product = p; }
	public TxnRange getTxnRange() {
		return txnRange;
	}
	public void setTxnRange(TxnRange txnRange) {
		this.txnRange = txnRange;
	}
    
}