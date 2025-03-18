package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Index;

@Entity
@Table(name = "zone_reward",
       indexes = @Index(name = "unique_txn_range_id", columnList = "txn_range_id", unique = true))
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
    
    @Id
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "txn_range_id")
    private Integer txnRangeId;

    @Column(name = "zone_code", unique = true)
    private Integer zoneCode;

    @ManyToOne
    @JoinColumn(name = "product_id", insertable = false, updatable = false)
    private Product product;

    // Getters and Setters
    public Integer getZoneId() { return zoneId; }
    public void setZoneId(Integer zoneId) { this.zoneId = zoneId; }
    public Integer getHierarchyId() { return hierarchyId; }
    public void setHierarchyId(Integer hierarchyId) { this.hierarchyId = hierarchyId; }
    public Integer getTxnType() { return txnType; }
    public void setTxnType(Integer txnType) { this.txnType = txnType; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { 
        this.product = product;
        this.productId = product != null ? product.getProductId() : null;
    }
    public Integer getTxnRangeId() { return txnRangeId; }
    public void setTxnRangeId(Integer txnRangeId) { this.txnRangeId = txnRangeId; }
    public Integer getZoneCode() { return zoneCode; }
    public void setZoneCode(Integer zoneCode) { this.zoneCode = zoneCode; }
}