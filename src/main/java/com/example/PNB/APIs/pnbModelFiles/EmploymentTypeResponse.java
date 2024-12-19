package com.example.PNB.APIs.pnbModelFiles;

import java.security.Timestamp;

public class EmploymentTypeResponse {

	
	
	 private Long id;
	    private String salaried;
	    private String selfEmployedProfessional;
	    private String selfEmployedNonPro;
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
		public Timestamp getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(Timestamp createdAt) {
			this.createdAt = createdAt;
		}
	    
	    
}
