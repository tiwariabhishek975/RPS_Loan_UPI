package com.example.PNB.APIs.PNBEntity;





import javax.persistence.Column;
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

    @Column(name = "product_id")  // Explicitly map to the database column
    private String productId;

    @Column(name = "product_code")
    private String productCode;

    @Column(name = "description")
    private String description;

    @Column(name = "purpose_of_loan_code")
    private String purposeOfLoanCode;

    @Column(name = "purpose_of_loan_description")
    private String purposeOfLoanDescription;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPurposeOfLoanCode() {
		return purposeOfLoanCode;
	}

	public void setPurposeOfLoanCode(String purposeOfLoanCode) {
		this.purposeOfLoanCode = purposeOfLoanCode;
	}

	public String getPurposeOfLoanDescription() {
		return purposeOfLoanDescription;
	}

	public void setPurposeOfLoanDescription(String purposeOfLoanDescription) {
		this.purposeOfLoanDescription = purposeOfLoanDescription;
	}

	
    
    
    

    // Getters and Setters
}