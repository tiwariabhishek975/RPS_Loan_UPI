package com.Leadservices.API.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "hl_leads")
public class UserAssetDetailsL5Entity {

	@Id
	
    //@Column(name = "kam_id")
    //private Integer kamId;
	@Column(name = "mobile_number", unique = true)
	private String mobileNumber;
     
	@Column(name = "asset_level")
    private String level;	

    @Column(name = "asset_address")
    private String address;

    @Column(name = "asset_village")
    private String village;

    @Column(name = "asset_city")
    private String city;

    @Column(name = "asset_state")
    private String state;

    @Column(name = "builder_name_project_c")
    private String builderNameProjectC;

    @Column(name = "cost_of_home_flat_c")
    private String costOfHomeFlatC;

    @Column(name = "cost_of_land_plot_c")
    private String costOfLandPlotC;

    @Column(name = "cost_of_construction_c")
    private String costOfConstructionC;

    @Column(name = "cost_of_property_c")
    private String costOfPropertyC;

    @Column(name = "outstanding_loan_balance_c")
    private String outstandingLoanBalanceC;

    @Column(name = "start_month_of_current_loan_c")
    private String startMonthOfCurrentLoanC;

    @Column(name = "estimated_market_value_of_property_c")
    private String estimatedMarketValueOfPropertyC;

    @Column(name = "loan_top_up_amount_requested_c")
    private String loanTopUpAmountRequestedC;

    @Column(name = "which_bank_is_the_loan_currently_with_c")
    private String whichBankIsTheLoanCurrentlyWithC;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_date")
    private LocalDateTime createDate;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_date")
    private LocalDateTime updateDate;
    
    

    
    
	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	

	

	

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getBuilderNameProjectC() {
		return builderNameProjectC;
	}

	public void setBuilderNameProjectC(String builderNameProjectC) {
		this.builderNameProjectC = builderNameProjectC;
	}

	public String getCostOfHomeFlatC() {
		return costOfHomeFlatC;
	}

	public void setCostOfHomeFlatC(String costOfHomeFlatC) {
		this.costOfHomeFlatC = costOfHomeFlatC;
	}

	public String getCostOfLandPlotC() {
		return costOfLandPlotC;
	}

	public void setCostOfLandPlotC(String costOfLandPlotC) {
		this.costOfLandPlotC = costOfLandPlotC;
	}

	public String getCostOfConstructionC() {
		return costOfConstructionC;
	}

	public void setCostOfConstructionC(String costOfConstructionC) {
		this.costOfConstructionC = costOfConstructionC;
	}

	public String getCostOfPropertyC() {
		return costOfPropertyC;
	}

	public void setCostOfPropertyC(String costOfPropertyC) {
		this.costOfPropertyC = costOfPropertyC;
	}

	public String getOutstandingLoanBalanceC() {
		return outstandingLoanBalanceC;
	}

	public void setOutstandingLoanBalanceC(String outstandingLoanBalanceC) {
		this.outstandingLoanBalanceC = outstandingLoanBalanceC;
	}

	public String getStartMonthOfCurrentLoanC() {
		return startMonthOfCurrentLoanC;
	}

	public void setStartMonthOfCurrentLoanC(String startMonthOfCurrentLoanC) {
		this.startMonthOfCurrentLoanC = startMonthOfCurrentLoanC;
	}

	public String getEstimatedMarketValueOfPropertyC() {
		return estimatedMarketValueOfPropertyC;
	}

	public void setEstimatedMarketValueOfPropertyC(String estimatedMarketValueOfPropertyC) {
		this.estimatedMarketValueOfPropertyC = estimatedMarketValueOfPropertyC;
	}

	public String getLoanTopUpAmountRequestedC() {
		return loanTopUpAmountRequestedC;
	}

	public void setLoanTopUpAmountRequestedC(String loanTopUpAmountRequestedC) {
		this.loanTopUpAmountRequestedC = loanTopUpAmountRequestedC;
	}

	public String getWhichBankIsTheLoanCurrentlyWithC() {
		return whichBankIsTheLoanCurrentlyWithC;
	}

	public void setWhichBankIsTheLoanCurrentlyWithC(String whichBankIsTheLoanCurrentlyWithC) {
		this.whichBankIsTheLoanCurrentlyWithC = whichBankIsTheLoanCurrentlyWithC;
	}
    
    
    
    
    
}