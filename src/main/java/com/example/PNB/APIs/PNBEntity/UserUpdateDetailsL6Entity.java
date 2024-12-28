package com.example.PNB.APIs.PNBEntity;

import java.time.LocalDate;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "user_update_details_l6", uniqueConstraints = {
        @UniqueConstraint(columnNames = "mobile_number")
})
public class UserUpdateDetailsL6Entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "aadhaar_card_image")
    private String aadhaarCardImage;

    @Column(name = "aadhaar_number")
    private String aadhaarNumber;

    @Column(name = "address_proof")
    private String addressProof;

    @Column(name = "address_proof_image")
    private String addressProofImage;

    @Column(name = "assets_details")
    private String assetsDetails;

    @Column(name = "assets_image")
    private String assetsImage;

    @Column(name = "bank_account_no")
    private String bankAccountNo;

    @Column(name = "bank_branch_name")
    private String bankBranchName;

    @Column(name = "bank_ifsc_code")
    private String bankIfscCode;

    @Column(name = "bank_user_name")
    private String bankUserName;

    @Column(name = "curr_address")
    private String currAddress;

    @Column(name = "curr_address1")
    private String currAddress1;

    @Column(name = "curr_address2")
    private String currAddress2;

    @Column(name = "curr_city")
    private String currCity;

    @Column(name = "curr_district")
    private String currDistrict;

    @Column(name = "curr_pincode")
    private String currPincode;

    @Column(name = "curr_state")
    private String currState;

    @Column(name = "customer_first_name")
    private String customerFirstName;

    @Column(name = "customer_type")
    private String customerType;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "ekyc_status")
    private String ekycStatus;

    @Column(name = "emp_type")
    private String empType;

    @Column(name = "gender")
    private String gender;

    @Column(name = "id_proof")
    private String idProof;

    @Column(name = "id_proof_image")
    private String idProofImage;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "nature_loan")
    private String natureLoan;

    @Column(name = "pan")
    private String pan;

    @Column(name = "pan_card_no")
    private String panCardNo;

    @Column(name = "pan_image")
    private String panImage;

    @Column(name = "peeny_drops_status")
    private String peenyDropsStatus;

    @Column(name = "perm_address")
    private String permAddress;

    @Column(name = "perm_address1")
    private String permAddress1;

    @Column(name = "perm_address2")
    private String permAddress2;

    @Column(name = "perm_city")
    private String permCity;

    @Column(name = "perm_district")
    private String permDistrict;

    @Column(name = "perm_pincode")
    private String permPincode;

    @Column(name = "perm_state")
    private String permState;

    @Column(name = "primary_customer")
    private String primaryCustomer;

    @Column(name = "product_type")
    private String productType;

    @Column(name = "relations")
    private String relations;

    @Column(name = "vkyc_status")
    private String vkycStatus;

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getAadhaarCardImage() {
		return aadhaarCardImage;
	}

	public void setAadhaarCardImage(String aadhaarCardImage) {
		this.aadhaarCardImage = aadhaarCardImage;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	public String getAddressProof() {
		return addressProof;
	}

	public void setAddressProof(String addressProof) {
		this.addressProof = addressProof;
	}

	public String getAddressProofImage() {
		return addressProofImage;
	}

	public void setAddressProofImage(String addressProofImage) {
		this.addressProofImage = addressProofImage;
	}

	public String getAssetsDetails() {
		return assetsDetails;
	}

	public void setAssetsDetails(String assetsDetails) {
		this.assetsDetails = assetsDetails;
	}

	public String getAssetsImage() {
		return assetsImage;
	}

	public void setAssetsImage(String assetsImage) {
		this.assetsImage = assetsImage;
	}

	public String getBankAccountNo() {
		return bankAccountNo;
	}

	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}

	public String getBankBranchName() {
		return bankBranchName;
	}

	public void setBankBranchName(String bankBranchName) {
		this.bankBranchName = bankBranchName;
	}

	public String getBankIfscCode() {
		return bankIfscCode;
	}

	public void setBankIfscCode(String bankIfscCode) {
		this.bankIfscCode = bankIfscCode;
	}

	public String getBankUserName() {
		return bankUserName;
	}

	public void setBankUserName(String bankUserName) {
		this.bankUserName = bankUserName;
	}

	public String getCurrAddress() {
		return currAddress;
	}

	public void setCurrAddress(String currAddress) {
		this.currAddress = currAddress;
	}

	public String getCurrAddress1() {
		return currAddress1;
	}

	public void setCurrAddress1(String currAddress1) {
		this.currAddress1 = currAddress1;
	}

	public String getCurrAddress2() {
		return currAddress2;
	}

	public void setCurrAddress2(String currAddress2) {
		this.currAddress2 = currAddress2;
	}

	public String getCurrCity() {
		return currCity;
	}

	public void setCurrCity(String currCity) {
		this.currCity = currCity;
	}

	public String getCurrDistrict() {
		return currDistrict;
	}

	public void setCurrDistrict(String currDistrict) {
		this.currDistrict = currDistrict;
	}

	public String getCurrPincode() {
		return currPincode;
	}

	public void setCurrPincode(String currPincode) {
		this.currPincode = currPincode;
	}

	public String getCurrState() {
		return currState;
	}

	public void setCurrState(String currState) {
		this.currState = currState;
	}

	public String getCustomerFirstName() {
		return customerFirstName;
	}

	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getEkycStatus() {
		return ekycStatus;
	}

	public void setEkycStatus(String ekycStatus) {
		this.ekycStatus = ekycStatus;
	}

	public String getEmpType() {
		return empType;
	}

	public void setEmpType(String empType) {
		this.empType = empType;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getIdProof() {
		return idProof;
	}

	public void setIdProof(String idProof) {
		this.idProof = idProof;
	}

	public String getIdProofImage() {
		return idProofImage;
	}

	public void setIdProofImage(String idProofImage) {
		this.idProofImage = idProofImage;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getNatureLoan() {
		return natureLoan;
	}

	public void setNatureLoan(String natureLoan) {
		this.natureLoan = natureLoan;
	}

	public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getPanCardNo() {
		return panCardNo;
	}

	public void setPanCardNo(String panCardNo) {
		this.panCardNo = panCardNo;
	}

	public String getPanImage() {
		return panImage;
	}

	public void setPanImage(String panImage) {
		this.panImage = panImage;
	}

	public String getPeenyDropsStatus() {
		return peenyDropsStatus;
	}

	public void setPeenyDropsStatus(String peenyDropsStatus) {
		this.peenyDropsStatus = peenyDropsStatus;
	}

	public String getPermAddress() {
		return permAddress;
	}

	public void setPermAddress(String permAddress) {
		this.permAddress = permAddress;
	}

	public String getPermAddress1() {
		return permAddress1;
	}

	public void setPermAddress1(String permAddress1) {
		this.permAddress1 = permAddress1;
	}

	public String getPermAddress2() {
		return permAddress2;
	}

	public void setPermAddress2(String permAddress2) {
		this.permAddress2 = permAddress2;
	}

	public String getPermCity() {
		return permCity;
	}

	public void setPermCity(String permCity) {
		this.permCity = permCity;
	}

	public String getPermDistrict() {
		return permDistrict;
	}

	public void setPermDistrict(String permDistrict) {
		this.permDistrict = permDistrict;
	}

	public String getPermPincode() {
		return permPincode;
	}

	public void setPermPincode(String permPincode) {
		this.permPincode = permPincode;
	}

	public String getPermState() {
		return permState;
	}

	public void setPermState(String permState) {
		this.permState = permState;
	}

	public String getPrimaryCustomer() {
		return primaryCustomer;
	}

	public void setPrimaryCustomer(String primaryCustomer) {
		this.primaryCustomer = primaryCustomer;
	}

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getRelations() {
		return relations;
	}

	public void setRelations(String relations) {
		this.relations = relations;
	}

	public String getVkycStatus() {
		return vkycStatus;
	}

	public void setVkycStatus(String vkycStatus) {
		this.vkycStatus = vkycStatus;
	}


    // Getters and Setters
    
    
    
	}