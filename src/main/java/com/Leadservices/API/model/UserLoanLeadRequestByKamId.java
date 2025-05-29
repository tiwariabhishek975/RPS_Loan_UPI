package com.Leadservices.API.model;

import lombok.Data;

@Data
public class UserLoanLeadRequestByKamId {
	 private Integer kamId;

	public Integer getKamId() {
		return kamId;
	}

	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}
	 
	 

}
