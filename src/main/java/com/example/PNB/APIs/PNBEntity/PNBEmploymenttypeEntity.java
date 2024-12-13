package com.example.PNB.APIs.PNBEntity;

import java.sql.Timestamp;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Emplyment_type")
public class PNBEmploymenttypeEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String salaried;
	private String  self_employed_professional;
	private String self_employed_non_pro;
	private Timestamp createdAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getSalaried() {
		return salaried;
	}
	public void setSalaried(String salaried) {
		this.salaried = salaried;
	}
	public String getSelf_employed_professional() {
		return self_employed_professional;
	}
	public void setSelf_employed_professional(String self_employed_professional) {
		this.self_employed_professional = self_employed_professional;
	}
	public String getSelf_employed_non_pro() {
		return self_employed_non_pro;
	}
	public void setSelf_employed_non_pro(String self_employed_non_pro) {
		this.self_employed_non_pro = self_employed_non_pro;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
	
	
	

}
