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

//HierarchyReward.java
@Entity
@Table(name = "hierarchy_reward")
public class HierarchyReward {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long hId;
 
 @Column(nullable = false)
 private Integer hierarchyLevel;
 
 @ManyToOne
 @JoinColumn(name = "role_id")
 private Role role;
 
 @Column(nullable = false)
 private Double rewardPercentage;

public Long gethId() {
	return hId;
}

public void sethId(Long hId) {
	this.hId = hId;
}

public Integer getHierarchyLevel() {
	return hierarchyLevel;
}

public void setHierarchyLevel(Integer hierarchyLevel) {
	this.hierarchyLevel = hierarchyLevel;
}

public Role getRole() {
	return role;
}

public void setRole(Role role) {
	this.role = role;
}

public Double getRewardPercentage() {
	return rewardPercentage;
}

public void setRewardPercentage(Double rewardPercentage) {
	this.rewardPercentage = rewardPercentage;
}

 // Getters and Setters
}