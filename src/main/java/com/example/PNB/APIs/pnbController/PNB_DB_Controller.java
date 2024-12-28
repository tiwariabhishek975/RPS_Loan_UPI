package com.example.PNB.APIs.pnbController;

import java.time.LocalDateTime;

import java.util.List;




import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.PNB.APIs.PNBEntity.EmploymenttypeEntity;
import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;
import com.example.PNB.APIs.PNBEntity.PNBLoantableEntity;
import com.example.PNB.APIs.PNBEntity.PNBProductEntity;
import com.example.PNB.APIs.PNBEntity.UserUpdateDetailsL6Entity;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Request;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Response;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadResponse;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequestByDate;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequestByKamId;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationResponse;
import com.example.PNB.APIs.pnbModelFiles.OTPRequest;
import com.example.PNB.APIs.pnbModelFiles.OtpValidationRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBAuthOTPResponse;
import com.example.PNB.APIs.pnbModelFiles.PNBDedupeMobileUserRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBDedupeMobileUserResponse;
import com.example.PNB.APIs.pnbModelFiles.PNBLoanScreenRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBLoanScreenResponse;
import com.example.PNB.APIs.pnbModelFiles.PNBLoantableRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBLoantableResponse;
import com.example.PNB.APIs.pnbModelFiles.PNBProductRequest;
import com.example.PNB.APIs.pnbModelFiles.PNBProductResponse;
import com.example.PNB.APIs.pnbModelFiles.RelationTypeRequest;
import com.example.PNB.APIs.pnbModelFiles.RelationTypeResponse;
import com.example.PNB.APIs.pnbModelFiles.UserAssetDetailsL5Request;
import com.example.PNB.APIs.pnbModelFiles.UserAssetDetailsL5Response;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Response;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Response;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsRequest;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsResponse;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Request;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Response;
import com.example.PNB.APIs.pnbModelFiles.UserUpdateDetailsL6Request;
import com.example.PNB.APIs.pnbModelFiles.UserUpdateDetailsL6Response;
import com.example.PNB.APIs.pnbServices.CoapplicantDetailsL4Service;
import com.example.PNB.APIs.pnbServices.CustomerLeadService;
import com.example.PNB.APIs.pnbServices.EmploymenttypeService;
import com.example.PNB.APIs.pnbServices.LeadGenerationService;
import com.example.PNB.APIs.pnbServices.PNBAuthOTPService;
import com.example.PNB.APIs.pnbServices.PNBDedupeMobileUserService;
import com.example.PNB.APIs.pnbServices.PNBLoanScreenService;
import com.example.PNB.APIs.pnbServices.PNBLoantableService;
import com.example.PNB.APIs.pnbServices.PNBProductService;
import com.example.PNB.APIs.pnbServices.RelationTypeService;
import com.example.PNB.APIs.pnbServices.UserAssetDetailsL5Service;
import com.example.PNB.APIs.pnbServices.UserDemographyIDDetailsL2Service;
import com.example.PNB.APIs.pnbServices.UserDemographyL1Service;
import com.example.PNB.APIs.pnbServices.UserDetailsService;
import com.example.PNB.APIs.pnbServices.UserOccupationDetailsL3Service;
import com.example.PNB.APIs.pnbServices.UserUpdateDetailsL6Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/loanleads")
public class PNB_DB_Controller {

    private static final Logger logger = LogManager.getLogger(PNB_DB_Controller.class);
    private final CustomerLeadService customerLeadService;
    private final PNBProductService pnbProductService;
    private final RelationTypeService relationTypeService;
    private final PNBLoantableService pnbLoantableService;
    private final PNBAuthOTPService pnbAuthOTPService;
    private final PNBLoanScreenService pnbLoanScreenService;
    private final PNBDedupeMobileUserService pnbDedupeMobileUserService;
    private final EmploymenttypeService employmenttypeService;
    private final UserDemographyL1Service userDemographyL1Service;
    private final UserDemographyIDDetailsL2Service userDemographyIDDetailsL2Service;
    private final UserOccupationDetailsL3Service userOccupationDetailsL3Service;
    private final CoapplicantDetailsL4Service coapplicantDetailsL4Service;
    private final UserAssetDetailsL5Service userAssetDetailsL5Service;
    private final UserUpdateDetailsL6Service userUpdateDetailsL6Service;
    private final UserDetailsService userDetailsService;
    private final  LeadGenerationService leadGenerationService;

    @Autowired
    public PNB_DB_Controller(CustomerLeadService customerLeadService, PNBProductService pnbProductService, RelationTypeService relationTypeService, PNBLoantableService pnbLoantableService, PNBAuthOTPService pnbAuthOTPService, PNBLoanScreenService pnbLoanScreenService, PNBDedupeMobileUserService pnbDedupeMobileUserService, UserDemographyL1Service userDemographyL1Service, UserDemographyIDDetailsL2Service userDemographyIDDetailsL2Service, UserOccupationDetailsL3Service userOccupationDetailsL3Service, CoapplicantDetailsL4Service coapplicantDetailsL4Service, UserAssetDetailsL5Service userAssetDetailsL5Service, UserUpdateDetailsL6Service userUpdateDetailsL6Service, UserDetailsService userDetailsService, LeadGenerationService leadGenerationService, EmploymenttypeService employmenttypeService) {
        this.customerLeadService = customerLeadService;
        this.pnbProductService = pnbProductService;
        this.relationTypeService = relationTypeService;
        this.pnbLoantableService = pnbLoantableService;
        this.pnbAuthOTPService = pnbAuthOTPService;
        this.pnbLoanScreenService = pnbLoanScreenService;
        this.pnbDedupeMobileUserService = pnbDedupeMobileUserService;
        this.employmenttypeService = employmenttypeService;
        this.userDemographyL1Service = userDemographyL1Service;
        this.userDemographyIDDetailsL2Service = userDemographyIDDetailsL2Service;
        this.userOccupationDetailsL3Service = userOccupationDetailsL3Service;
        this.coapplicantDetailsL4Service = coapplicantDetailsL4Service;
        this.userAssetDetailsL5Service = userAssetDetailsL5Service;
        this.userUpdateDetailsL6Service = userUpdateDetailsL6Service;
        this.userDetailsService = userDetailsService;
        this. leadGenerationService =  leadGenerationService;
    }

    
    
    ////////Customer lead////////
    
    
    
 // Create Customer Lead
    @PostMapping("/Retail-Customer-lead")
    public ResponseEntity<CustomerLeadResponse> createCustomerLead(@RequestBody CustomerLeadRequest request) {
        CustomerLeadResponse response = customerLeadService.createCustomerLead(request);
        return ResponseEntity.ok(response);
    }

  /*  @GetMapping("/get-Customer-lead/{mobileNumber}")
    public ResponseEntity<CustomerLeadResponse> getCustomerLead(@PathVariable String mobileNumber) {
        CustomerLeadResponse response = customerLeadService.getCustomerLeadByMobileNumber(mobileNumber);
        return ResponseEntity.ok(response);
    } */
    
    @GetMapping("/get-all-customer-leads")
    public ResponseEntity<List<CustomerLeadResponse>> getAllCustomerLeads() {
        List<CustomerLeadResponse> responses = customerLeadService.getAllCustomerLeads();
        return ResponseEntity.ok(responses);
    }


    
    
    
    /////////////////PNB Product////////////////
    
    
    @GetMapping("/Product-lead")
    public List<PNBProductEntity> getAllProductLead() {
        logger.info("GET request received for fetching all products leads");
        return pnbProductService.getAllData();
    }

    @GetMapping("/Product-lead/{id}")
    public ResponseEntity<PNBProductEntity> getProductById(@PathVariable Long id) {
        logger.info("GET request received for fetching product lead with ID: {}", id);
        Optional<PNBProductEntity> product = pnbProductService.getProductById(id);
        return product.map(ResponseEntity::ok)
                .orElseGet(() -> {
                    logger.warn("Product lead with ID: {} not found", id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
                });
    }

    @PostMapping("/Product-lead")
    public ResponseEntity<PNBProductResponse> createProduct(@RequestBody PNBProductRequest productRequest) {
        logger.info("POST request received for creating new customer lead: {}", productRequest);

        try {
        	PNBProductEntity productEntity = new PNBProductEntity();
            BeanUtils.copyProperties(productRequest, productEntity);

            PNBProductEntity savedProduct = pnbProductService.saveProduct(productEntity);

            PNBProductResponse productResponse = new PNBProductResponse();
            BeanUtils.copyProperties(savedProduct, productResponse);

            return new ResponseEntity<>(productResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            logger.error("Error occurred while creating customer lead: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    @DeleteMapping("/Product-lead/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        logger.info("DELETE request received for deleting product lead with ID: {}", id);
        boolean isDeleted = pnbProductService.deleteProductById(id);
        if (isDeleted) {
            logger.info("Product lead with ID: {} deleted successfully", id);
            return new ResponseEntity<>("Product Lead deleted successfully.", HttpStatus.OK);
        } else {
            logger.warn("Product lead with ID: {} not found", id);
            return new ResponseEntity<>("Product Lead not found.", HttpStatus.NOT_FOUND);
        }
    }
    
    
    
    ////////////////////////////////Relation Type APIs///////////////////////////////
    
    
    @PostMapping("/Create-Relationtype")
    public ResponseEntity<RelationTypeResponse> createRelation(@RequestBody RelationTypeRequest request) {
        RelationTypeResponse response = relationTypeService.createOrUpdateRelation(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/GetRelationtype/{id}")
    public ResponseEntity<RelationTypeResponse> getRelationById(@PathVariable Long id) {
        RelationTypeResponse response = relationTypeService.getRelationById(id);
        return ResponseEntity.ok(response);
    }
    
    
    
    
    
    
    
    /////////////////////PNB Loan Table///////////////
    
    
    
    

    @GetMapping("/Loan-Table")
    public List<PNBLoantableEntity> getAllLoan() {
        logger.info("GET request received for fetching all Loans leads");
        return pnbLoantableService.getAllData();
    }

    @GetMapping("/Loan-Table/{id}")
    public ResponseEntity<PNBLoantableEntity> getLoanById(@PathVariable Long id) {
        logger.info("GET request received for fetching Loan Detail with ID: {}", id);
        Optional<PNBLoantableEntity> loan = pnbLoantableService.getLoanById(id);
        return loan.map(ResponseEntity::ok)
                .orElseGet(() -> {
                    logger.warn("Loan detai lead with ID: {} not found", id);
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
                });
    }

    @PostMapping("/Loan-Table")
    public ResponseEntity<PNBLoantableResponse> createLoan(@RequestBody PNBLoantableRequest loanRequest) {
        logger.info("POST request received for creating new loan lead: {}", loanRequest);

        try {
        	PNBLoantableEntity loanEntity = new PNBLoantableEntity();
            BeanUtils.copyProperties(loanRequest, loanEntity);

            PNBLoantableEntity savedLoan = pnbLoantableService.saveLoan(loanEntity);

            PNBLoantableResponse loanResponse = new PNBLoantableResponse();
            BeanUtils.copyProperties(savedLoan, loanResponse);

            return new ResponseEntity<>(loanResponse, HttpStatus.CREATED);
        } catch (Exception e) {
            logger.error("Error occurred while creating loan lead: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    @DeleteMapping("/Loan-Table/{id}")
    public ResponseEntity<String> deleteLoan(@PathVariable Long id) {
        logger.info("DELETE request received for deleting loan lead with ID: {}", id);
        boolean isDeleted = pnbLoantableService.deleteLoanById(id);
        if (isDeleted) {
            logger.info("Loan lead with ID: {} deleted successfully", id);
            return new ResponseEntity<>("Product Lead deleted successfully.", HttpStatus.OK);
        } else {
            logger.warn("Loan lead with ID: {} not found", id);
            return new ResponseEntity<>("Loan Lead not found.", HttpStatus.NOT_FOUND);
        }
    }
    
    ///////////////PNB Employment Type///////////////////////////
    
    @GetMapping("/Get-Emplyoment-type")
    public List<EmploymenttypeEntity> getAllEmploymentTypes() {
        return employmenttypeService.getAllEmploymentTypes();
    }

    @GetMapping("/Get-Emplyoment-type/{id}")
    public Optional<EmploymenttypeEntity> getEmploymentTypeById(@PathVariable Long id) {
        return employmenttypeService.getEmploymentTypeById(id);
    }

    
    @PostMapping("/Ceate-Employment-type")
    public EmploymenttypeEntity saveEmploymentType(@RequestBody EmploymenttypeEntity request) {
        return employmenttypeService.saveEmploymentType(request);
    }
    
    
    
    
    //////////////PNB Customer OTP Validate by Mobile number///////////////
    
    
 // Endpoint to generate OTP
    @PostMapping("/generate-otp-by-string")
    public ResponseEntity<PNBAuthOTPResponse> generateOtpByString(@RequestBody String mobileNumber) {
        // Convert mobileNumber to PNBAuthOTPRequest if needed
        PNBAuthOTPRequest request = new PNBAuthOTPRequest();
        request.setMobileNumber(mobileNumber);
        PNBAuthOTPResponse response = pnbAuthOTPService.generateOtp(request);
        return ResponseEntity.ok(response);
    }

    
    @PostMapping("/PNBvalidate-otp")
    public ResponseEntity<PNBAuthOTPResponse> validateOtp(@Valid @RequestBody OtpValidationRequest otpValidationRequest) {
        PNBAuthOTPResponse response = pnbAuthOTPService.validateOtp(otpValidationRequest);
        return ResponseEntity.ok(response);
    }
    
    
    
    
    
    
    
    
    /////////////////////////////////////Loan Screen/////////////////////////////////////////////
    
    @PostMapping("/generate-otp")
    public ResponseEntity<PNBLoanScreenResponse> generateOtp(@RequestParam String mobileNumber) {
    	PNBLoanScreenResponse response = pnbLoanScreenService.generateOtp(mobileNumber);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/validate-otp")
    public ResponseEntity<PNBLoanScreenResponse> validateOtp(@Valid @RequestBody OTPRequest otpRequest) {
    	PNBLoanScreenResponse response = pnbLoanScreenService.validateOtp(otpRequest);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/submit")
    public ResponseEntity<PNBLoanScreenResponse> submitLoanDetails(@Valid @RequestBody PNBLoanScreenRequest pnbLoanScreenRequest) {
    	PNBLoanScreenResponse response = pnbLoanScreenService.submitLoanDetails(pnbLoanScreenRequest);
        return ResponseEntity.ok(response);
    }
    
    
    
    
    //////////////////////////////////Dedupe Mobile user APIs///////////////////////////////////////

    
    @PostMapping("/dedupe")
    public ResponseEntity<PNBDedupeMobileUserResponse> dedupeMobileUser(@RequestBody PNBDedupeMobileUserRequest request) {
    	PNBDedupeMobileUserResponse response = pnbDedupeMobileUserService.dedupeMobileUser(request);
        return ResponseEntity.ok(response);
    }
    
    
  /////////////////////////////////////User Demographic L1 .API//////////////////////////////
    
    @PostMapping("/user-demography-L1")
    public ResponseEntity<UserDemographyL1Response> createUser(@RequestBody UserDemographyL1Request request) {
    	UserDemographyL1Response response = userDemographyL1Service.createOrUpdateUser(request);
        return ResponseEntity.ok(response);
    }
    
  /*  
 // Get all user data
    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userDemographyService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // Get user by mobile number
    @GetMapping("/find/{mobileNumber}")
    public ResponseEntity<UserDemographyL1Response> getUserByMobileNumber(@PathVariable String mobileNumber) {
        UserDemographyL1Response response = userDemographyService.getUserByMobileNumber(mobileNumber);
        return ResponseEntity.ok(response);
    }*/

////////////////////////////////////UserDemographyIDDetailsL2 .API//////////////////////////////////////////

    
    @PostMapping("/user-demographyID-L2")
    public ResponseEntity<UserDemographyIDDetailsL2Response> createUser(@RequestBody UserDemographyIDDetailsL2Request request) {
    	UserDemographyIDDetailsL2Response response = userDemographyIDDetailsL2Service.createOrUpdateUser(request);
        return ResponseEntity.ok(response);
    }
    
    
    
    
////////////////////////////////////////////////UserOccupationDetailsL3 .APIs///////////////////////////////////////////
    
    
    
    @PostMapping("/user-occupation-L3")
    public UserOccupationDetailsL3Response saveEmploymentDetails(@RequestBody UserOccupationDetailsL3Request request) {
        logger.info("Received request to save employment details for mobile number: {}", request.getMobileNumber());
        return userOccupationDetailsL3Service.saveEmploymentDetails(request);
    }    
    
///////////////////////////////////////////////CoapplicantDetailsL4Service .API/////////////////////////////////////////
    
    
    @PostMapping("/coapplicant-l4")
    public CoapplicantDetailsL4Response createCoapplicant(@RequestBody CoapplicantDetailsL4Request request) {
        logger.info("Received request to create or update co-applicant with mobile number: {}", request.getMobileNumber());
        CoapplicantDetailsL4Response response = coapplicantDetailsL4Service.createOrUpdateCoapplicant(request);
        if ("Mobile number already exists.".equals(response.getMessage())) {
            logger.warn("Mobile number {} already exists. Returning existing co-applicant details.", request.getMobileNumber());
        } else {
            logger.info("Successfully created new co-applicant with mobile number: {}", request.getMobileNumber());
        }
        return response;
    }
    
    
    
////////////////////////////////////////////UserAssetsDetailsL5 .API//////////////////////////////////////////////////////
    
    @PostMapping("/User-Asset-DetailsL5")
    public UserAssetDetailsL5Response saveAssetDetails(@RequestBody UserAssetDetailsL5Request request) {
        logger.info("Received request to save asset details for mobile number: {}", request.getMobileNumber());
        return userAssetDetailsL5Service.saveAssetDetails(request);
    }
    
    
    
/////////////////////////////////UserUpdateDetailsL6 .API///////////////////////////////////////////////////////////////
    
    

    @PutMapping("/user-update-details-l6")
    public UserUpdateDetailsL6Response updateUserDetails(@RequestBody UserUpdateDetailsL6Request request) {
        logger.info("Received request to update user details for mobile number: {}", request.getMobileNumber());
        UserUpdateDetailsL6Response response = userUpdateDetailsL6Service.updateUserDetails(request);
        logger.info("User details updated successfully for mobile number: {}", request.getMobileNumber());
        return response;
    }

    @GetMapping("/user-details-l6/{mobileNumber}")
    public UserUpdateDetailsL6Response getUserDetails(@PathVariable String mobileNumber) {
        logger.info("Received request to fetch user details for mobile number: {}", mobileNumber);
        UserUpdateDetailsL6Response response = userUpdateDetailsL6Service.getUserDetails(mobileNumber);
        logger.info("User details fetched successfully for mobile number: {}", mobileNumber);
        return response;
    }	   
    

//////////////////////////////////////////////GetUserDetails .API/////////////////////////////////////////////////////////////////////    
    
    
    @PostMapping("/createOrUpdate")
    public ResponseEntity<UserDetailsResponse> createOrUpdateUser(@RequestBody UserDetailsRequest request) {
        logger.info("Received request to create or update user details.");
        UserDetailsResponse response = userDetailsService.createOrUpdateUser(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{mobileNumber}")
    public ResponseEntity<UserDetailsResponse> getUserByMobileNumber(@PathVariable String mobileNumber) {
        logger.info("Received request to fetch user details for mobile number: {}", mobileNumber);
        UserDetailsResponse response = userDetailsService.getUserByMobileNumber(mobileNumber);
        return ResponseEntity.ok(response);
    }
    
    
    
///////////////////////////////////////Lead Generation .APIs/////////////////////////////////////////////
    
    
 // 
 // POST: Create Lead
    @PostMapping("/create/lead-generation")
    public  LeadGenerationResponse createLead(@RequestBody  LeadGenerationRequest request) {
        return  leadGenerationService.createLead(request);
    }

    
    // Fetch Leads by KAM ID (RequestBody)
    @PostMapping("/filter-by-kamid")
    public List<LeadGenerationEntity> getLeadsByKamId(@RequestBody LeadGenerationRequestByKamId request) {
        return leadGenerationService.getLeadsByKamId(request.getKamId());
    }

    // Fetch Leads by Date Range (RequestBody)
    @PostMapping("/filter-by-date")
    public List<LeadGenerationEntity> getLeadsByDateRange(@RequestBody LeadGenerationRequestByDate request) {
        LocalDateTime start = LocalDateTime.parse(request.getStartDate());
        LocalDateTime end = LocalDateTime.parse(request.getEndDate());
        return leadGenerationService.getLeadsByDateRange(start, end);
    }
        
    
}
