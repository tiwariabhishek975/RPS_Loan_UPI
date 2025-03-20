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

//Role.java
@Entity
@Table(name = "roles")
public class Role {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long roleId;
 
 @Column(nullable = false)
 private String roleName;
 
 private Long relationshipRoleId;

public Long getRoleId() {
	return roleId;
}

public void setRoleId(Long roleId) {
	this.roleId = roleId;
}

public String getRoleName() {
	return roleName;
}

public void setRoleName(String roleName) {
	this.roleName = roleName;
}

public Long getRelationshipRoleId() {
	return relationshipRoleId;
}

public void setRelationshipRoleId(Long relationshipRoleId) {
	this.relationshipRoleId = relationshipRoleId;
}

 // Getters and Setters
}
