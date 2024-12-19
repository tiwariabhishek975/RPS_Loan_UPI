package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Emplyment_type")
public class EmploymenttypeEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String salaried;
	private String  selfEmployedProfessional;
	private String selfEmployedNonPro;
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
	public String getSelfEmployedProfessional() {
		return selfEmployedProfessional;
	}
	public void setSelfEmployedProfessional(String selfEmployedProfessional) {
		this.selfEmployedProfessional = selfEmployedProfessional;
	}
	public String getSelfEmployedNonPro() {
		return selfEmployedNonPro;
	}
	public void setSelfEmployedNonPro(String selfEmployedNonPro) {
		this.selfEmployedNonPro = selfEmployedNonPro;
	}
	
	
	
	
	

}
