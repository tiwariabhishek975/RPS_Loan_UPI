package com.example.PNB.APIs.PNBEntity;

import java.sql.Timestamp;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "pnb_product")
public class PNBProductEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String product_id;
	private String product_code;
	private String description;
	private String purpose_of_loan_code;
	private String purpose_of_loan_description;
	private Timestamp createdAt;
	
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProduct_id() {
		return product_id;
	}
	public void setProduct_id(String product_id) {
		this.product_id = product_id;
	}
	public String getProduct_code() {
		return product_code;
	}
	public void setProduct_code(String product_code) {
		this.product_code = product_code;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPurpose_of_loan_code() {
		return purpose_of_loan_code;
	}
	public void setPurpose_of_loan_code(String purpose_of_loan_code) {
		this.purpose_of_loan_code = purpose_of_loan_code;
	}
	public String getPurpose_of_loan_description() {
		return purpose_of_loan_description;
	}
	public void setPurpose_of_loan_description(String purpose_of_loan_description) {
		this.purpose_of_loan_description = purpose_of_loan_description;
	}
	public Timestamp getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}
