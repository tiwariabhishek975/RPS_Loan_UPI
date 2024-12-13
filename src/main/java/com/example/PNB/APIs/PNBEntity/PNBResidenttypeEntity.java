package com.example.PNB.APIs.PNBEntity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "pnb_residenttype")
public class PNBResidenttypeEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String resident_indian;
	private String nri_pio_holder;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getResident_indian() {
		return resident_indian;
	}
	public void setResident_indian(String resident_indian) {
		this.resident_indian = resident_indian;
	}
	public String getNri_pio_holder() {
		return nri_pio_holder;
	}
	public void setNri_pio_holder(String nri_pio_holder) {
		this.nri_pio_holder = nri_pio_holder;
	}
	
	
	    
    
}
