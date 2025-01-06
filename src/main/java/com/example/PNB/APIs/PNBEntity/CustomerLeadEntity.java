package com.example.PNB.APIs.PNBEntity;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "AHL_Lead_Loan")
public class CustomerLeadEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    @Column(name = "kam_id", nullable = false)
    private Integer kamId;
    
    
    
    private String customerFirstName;
    private String middleName;
    private String lastName;
    private Date dob;
    
    @Column(name = "mobile_number", nullable = false, unique = true)
    private String mobileNumber;

    private String aadhaarNumber;
    private String pan;
    private String permAddress;
    private String permAddress1;
    private String permAddress2;
    private String permCity;
    private String permDistrict;
    private String permState;
    private String permPincode;
    private String currAddress;
    private String currAddress1;
    private String currAddress2;
    private String currCity;
    private String currDistrict;
    private String currState;
    private String currPincode;
    private String empType;
    private String gender;
    private String natureLoan;
    private String relations;
    private String customerType;
    private Boolean primaryCustomer;
    private String productType;
    private String addressProof;
    private String idProof;
    @Lob
    @Basic(fetch = FetchType.EAGER)
    private byte[] addressProofImage;
    @Lob
    @Basic(fetch = FetchType.EAGER)
    private byte[] idProofImage;
    private String aadhaarCardNo;
    @Lob
    @Basic(fetch = FetchType.EAGER) 
    private byte[] aadhaarCardImage;
    private String panCardNo;
    @Lob
    @Basic(fetch = FetchType.EAGER)
    private byte[] panImage;
    private String assetsDetails;
    @Lob
    @Basic(fetch = FetchType.EAGER)
    private byte[] assetsImage;
    private String bankAccountNo;
    private String bankIfscCode;
    private String bankBranchName;
    private String bankUserName;
    private Boolean peenyDropsStatus;
    private Boolean ekycStatus;
    private Boolean vkycStatus;
    @Column(name = "create_date", nullable = false)
    private LocalDateTime createDate;

    @Column(name = "update_date", nullable = false)
    private LocalDateTime updateDate;
    @Column(name = "latitude", nullable = false)
    private Double latitude;

    @Column(name = "longitude", nullable = false)
    private Double longitude;
    
    
    
    
    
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
	public Integer getKamId() {
		return kamId;
	}
	public void setKamId(Integer kamId) {
		this.kamId = kamId;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public Long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
	public String getCustomerFirstName() {
		return customerFirstName;
	}
	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}
	public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getAadhaarNumber() {
		return aadhaarNumber;
	}
	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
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
	public String getPermState() {
		return permState;
	}
	public void setPermState(String permState) {
		this.permState = permState;
	}
	public String getPermPincode() {
		return permPincode;
	}
	public void setPermPincode(String permPincode) {
		this.permPincode = permPincode;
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
	public String getCurrState() {
		return currState;
	}
	public void setCurrState(String currState) {
		this.currState = currState;
	}
	public String getCurrPincode() {
		return currPincode;
	}
	public void setCurrPincode(String currPincode) {
		this.currPincode = currPincode;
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
	public String getNatureLoan() {
		return natureLoan;
	}
	public void setNatureLoan(String natureLoan) {
		this.natureLoan = natureLoan;
	}
	public String getRelations() {
		return relations;
	}
	public void setRelations(String relations) {
		this.relations = relations;
	}
	public String getCustomerType() {
		return customerType;
	}
	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}
	public Boolean getPrimaryCustomer() {
		return primaryCustomer;
	}
	public void setPrimaryCustomer(Boolean primaryCustomer) {
		this.primaryCustomer = primaryCustomer;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public String getAddressProof() {
		return addressProof;
	}
	public void setAddressProof(String addressProof) {
		this.addressProof = addressProof;
	}
	public String getIdProof() {
		return idProof;
	}
	public void setIdProof(String idProof) {
		this.idProof = idProof;
	}
	public byte[] getAddressProofImage() {
		return addressProofImage;
	}
	public void setAddressProofImage(byte[] addressProofImage) {
		this.addressProofImage = addressProofImage;
	}
	public byte[] getIdProofImage() {
		return idProofImage;
	}
	public void setIdProofImage(byte[] idProofImage) {
		this.idProofImage = idProofImage;
	}
	public String getAadhaarCardNo() {
		return aadhaarCardNo;
	}
	public void setAadhaarCardNo(String aadhaarCardNo) {
		this.aadhaarCardNo = aadhaarCardNo;
	}
	public byte[] getAadhaarCardImage() {
		return aadhaarCardImage;
	}
	public void setAadhaarCardImage(byte[] aadhaarCardImage) {
		this.aadhaarCardImage = aadhaarCardImage;
	}
	public String getPanCardNo() {
		return panCardNo;
	}
	public void setPanCardNo(String panCardNo) {
		this.panCardNo = panCardNo;
	}
	public byte[] getPanImage() {
		return panImage;
	}
	public void setPanImage(byte[] panImage) {
		this.panImage = panImage;
	}
	public String getAssetsDetails() {
		return assetsDetails;
	}
	public void setAssetsDetails(String assetsDetails) {
		this.assetsDetails = assetsDetails;
	}
	public byte[] getAssetsImage() {
		return assetsImage;
	}
	public void setAssetsImage(byte[] assetsImage) {
		this.assetsImage = assetsImage;
	}
	public String getBankAccountNo() {
		return bankAccountNo;
	}
	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}
	public String getBankIfscCode() {
		return bankIfscCode;
	}
	public void setBankIfscCode(String bankIfscCode) {
		this.bankIfscCode = bankIfscCode;
	}
	public String getBankBranchName() {
		return bankBranchName;
	}
	public void setBankBranchName(String bankBranchName) {
		this.bankBranchName = bankBranchName;
	}
	public String getBankUserName() {
		return bankUserName;
	}
	public void setBankUserName(String bankUserName) {
		this.bankUserName = bankUserName;
	}
	public Boolean getPeenyDropsStatus() {
		return peenyDropsStatus;
	}
	public void setPeenyDropsStatus(Boolean peenyDropsStatus) {
		this.peenyDropsStatus = peenyDropsStatus;
	}
	public Boolean getEkycStatus() {
		return ekycStatus;
	}
	public void setEkycStatus(Boolean ekycStatus) {
		this.ekycStatus = ekycStatus;
	}
	public Boolean getVkycStatus() {
		return vkycStatus;
	}
	public void setVkycStatus(Boolean vkycStatus) {
		this.vkycStatus = vkycStatus;
	}

    // Getters and setters
    
    
    
    // (Add getters and setters for all fields)
}