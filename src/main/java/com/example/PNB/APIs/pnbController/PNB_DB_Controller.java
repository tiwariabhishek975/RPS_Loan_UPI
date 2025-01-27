package com.example.PNB.APIs.pnbController;

import java.time.LocalDateTime;



import java.time.format.DateTimeParseException;
import java.util.Collections;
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

import com.example.PNB.APIs.PNBEntity.CoapplicantDetailsL4Entity;
import com.example.PNB.APIs.PNBEntity.CustomerLeadEntity;
import com.example.PNB.APIs.PNBEntity.EmploymenttypeEntity;
import com.example.PNB.APIs.PNBEntity.GetloanleadEntity;
import com.example.PNB.APIs.PNBEntity.LeadGenerationEntity;
import com.example.PNB.APIs.PNBEntity.LoanLeadEntity;
import com.example.PNB.APIs.PNBEntity.PNBLoantableEntity;
import com.example.PNB.APIs.PNBEntity.PNBProductEntity;
import com.example.PNB.APIs.PNBEntity.UserAssetDetailsL5Entity;
import com.example.PNB.APIs.PNBEntity.UserDemographyIDDetailsL2Entity;
import com.example.PNB.APIs.PNBEntity.UserLoanLeadEntity;
import com.example.PNB.APIs.PNBEntity.UserOccupationDetailsL3Entity;
import com.example.PNB.APIs.PNBEntity.UserUpdateDetailsL6Entity;
import com.example.PNB.APIs.pnbModelFiles.CoapplicantDetailsL4Request;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequestByDate;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadRequestByKamId;
import com.example.PNB.APIs.pnbModelFiles.CustomerLeadResponse;
import com.example.PNB.APIs.pnbModelFiles.GetloanleadkamidRequest;
import com.example.PNB.APIs.pnbModelFiles.GetloanleadkamiddateRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequest;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequestByDate;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationRequestByKamId;
import com.example.PNB.APIs.pnbModelFiles.LeadGenerationResponse;
import com.example.PNB.APIs.pnbModelFiles.LoanleadKamIdDateRequest;
import com.example.PNB.APIs.pnbModelFiles.LoanleadKamIdRequest;
import com.example.PNB.APIs.pnbModelFiles.MLeadDedupeRequest;
import com.example.PNB.APIs.pnbModelFiles.MLeadDedupeResponse;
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
import com.example.PNB.APIs.pnbModelFiles.UserDemographyIDDetailsL2Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Request;
import com.example.PNB.APIs.pnbModelFiles.UserDemographyL1Response;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsRequest;
import com.example.PNB.APIs.pnbModelFiles.UserDetailsResponse;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadRequest;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadRequestByKamId;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadRequestByKamIdDate;
import com.example.PNB.APIs.pnbModelFiles.UserLoanLeadResponse;
import com.example.PNB.APIs.pnbModelFiles.UserOccupationDetailsL3Request;
import com.example.PNB.APIs.pnbServices.CoapplicantDetailsL4Service;
import com.example.PNB.APIs.pnbServices.CustomerLeadService;
import com.example.PNB.APIs.pnbServices.EmploymenttypeService;
import com.example.PNB.APIs.pnbServices.GetloanleadService;
import com.example.PNB.APIs.pnbServices.LeadGenerationService;
import com.example.PNB.APIs.pnbServices.LoanLeadService;
import com.example.PNB.APIs.pnbServices.MLeadDedupeService;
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
import com.example.PNB.APIs.pnbServices.UserLoanLeadService;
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
    private final MLeadDedupeService mleadDedupeService;
    private final LoanLeadService loanLeadService;
    private final GetloanleadService getloanleadService;
    private final UserLoanLeadService userLoanLeadService;
    
    
    

    @Autowired
    public PNB_DB_Controller(CustomerLeadService customerLeadService, PNBProductService pnbProductService, RelationTypeService relationTypeService, PNBLoantableService pnbLoantableService, PNBAuthOTPService pnbAuthOTPService, PNBLoanScreenService pnbLoanScreenService, PNBDedupeMobileUserService pnbDedupeMobileUserService, UserDemographyL1Service userDemographyL1Service, UserDemographyIDDetailsL2Service userDemographyIDDetailsL2Service, UserOccupationDetailsL3Service userOccupationDetailsL3Service, CoapplicantDetailsL4Service coapplicantDetailsL4Service, UserAssetDetailsL5Service userAssetDetailsL5Service, UserUpdateDetailsL6Service userUpdateDetailsL6Service, UserDetailsService userDetailsService, LeadGenerationService leadGenerationService, EmploymenttypeService employmenttypeService, MLeadDedupeService mleadDedupeService, LoanLeadService loanLeadService, UserLoanLeadService userLoanLeadService, GetloanleadService getloanleadService) {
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
        this.mleadDedupeService = mleadDedupeService;
        this.loanLeadService = loanLeadService;
        this.userLoanLeadService = userLoanLeadService;
        this.getloanleadService = getloanleadService;
        
        
    }

    
    
//////////////Customer Lead Api for Loan///////////////////    
    
    
 // Retail-Customer Lead
    @PostMapping("/Retail-Customer-lead")
    public  CustomerLeadResponse createLead(@RequestBody  CustomerLeadRequest request) {
        return  customerLeadService.createLead(request);
    }
    
    
 // Fetch Leads by KAM ID (RequestBody)
    @PostMapping("/Get-Customer-lead-by-kamid")
    public List<CustomerLeadEntity> getLeadsByKamId(@RequestBody CustomerLeadRequestByKamId request) {
        return customerLeadService.getLeadsByKamId(request.getKamId());
    }
    
    
 // Fetch Leads by Date Range (RequestBody)
    @PostMapping("/Get-Customer-lead-by-Date")
    public List<CustomerLeadEntity> getLeadsByDateRange(@RequestBody CustomerLeadRequestByDate request) {
        LocalDateTime start = LocalDateTime.parse(request.getStartDate());
        LocalDateTime end = LocalDateTime.parse(request.getEndDate());
        return customerLeadService.getLeadsByDateRange(start, end);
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
    public PNBDedupeMobileUserResponse checkMobileNumber(@RequestBody PNBDedupeMobileUserRequest request) {
        return pnbDedupeMobileUserService.checkMobileNumber(request);
    }
    
    
  /////////////////////////////////////User Demographic L1 .API//////////////////////////////
    
    @PostMapping("/user-demography-L1")
    public UserDemographyL1Response saveUserDetails(@RequestBody UserDemographyL1Request request) {
        logger.info("Received request to save employment details for mobile number: {}", request.getMobileNumber());
        return userDemographyL1Service.saveUser(request);
    } 
  

////////////////////////////////////UserDemographyIDDetailsL2 .API//////////////////////////////////////////

    
    @PostMapping("/user-demographyID-L2")
    public ResponseEntity<UserDemographyIDDetailsL2Entity> saveUserDetails(@RequestBody UserDemographyIDDetailsL2Request request) {
        UserDemographyIDDetailsL2Entity savedEntity = userDemographyIDDetailsL2Service.saveUserDetails(request);
        return ResponseEntity.ok(savedEntity);
    }
    
    
    
////////////////////////////////////////////////UserOccupationDetailsL3 .APIs///////////////////////////////////////////
    
    
    
    @PostMapping("/user-occupation-L3")
    public ResponseEntity<UserOccupationDetailsL3Entity> saveUserDetails(@RequestBody UserOccupationDetailsL3Request request) {
    	UserOccupationDetailsL3Entity savedEntity = userOccupationDetailsL3Service.saveUserDetails(request);
    	return ResponseEntity.ok(savedEntity);
    }  
    
    
    
    
///////////////////////////////////////////////CoapplicantDetailsL4Service .API/////////////////////////////////////////
    
    
    @PostMapping("/coapplicant-l4")
    public ResponseEntity<CoapplicantDetailsL4Entity> saveUserDetails(@RequestBody CoapplicantDetailsL4Request request) {
    	CoapplicantDetailsL4Entity savedEntity = coapplicantDetailsL4Service.saveUserDetails(request);
    	return ResponseEntity.ok(savedEntity);
    } 
    
    
    
////////////////////////////////////////////UserAssetsDetailsL5 .API//////////////////////////////////////////////////////
    
    @PostMapping("/User-Asset-DetailsL5")
    public ResponseEntity<UserAssetDetailsL5Entity> saveUserDetails(@RequestBody UserAssetDetailsL5Request request) {
    	UserAssetDetailsL5Entity savedEntity = userAssetDetailsL5Service.saveUserDetails(request);
    	return ResponseEntity.ok(savedEntity);
    } 
    
    
    
    
/////////////////////////////////UserUpdateDetailsL6 .API///////////////////////////////////////////////////////////////
    
    

    @PutMapping("/user-update-details-l6")
    public UserUpdateDetailsL6Entity updateUserDetails(
            @RequestParam Integer kamId,
            @RequestParam String mobileNumber,
            @RequestBody UserUpdateDetailsL6Entity updatedDetails) {
        return userUpdateDetailsL6Service.updateUserDetails(kamId, mobileNumber, updatedDetails);
    }

    @GetMapping("/user-details-l6/{mobileNumber}")
    public ResponseEntity<UserUpdateDetailsL6Entity> getUserDetailsByMobileNumber(@PathVariable String mobileNumber) {
        Optional<UserUpdateDetailsL6Entity> user = userUpdateDetailsL6Service.getUserDetailsByMobileNumber(mobileNumber);
        
        // Check if user is present and return an appropriate response
        return user.map(ResponseEntity::ok) // If user is found, return 200 OK with user data
                   .orElseGet(() -> ResponseEntity.notFound().build()); // If not found, return 404 Not Found
    }
    
    
    
    
/////////////////////////////////////////////GET Loan leads by kamid and date @Vishal/////////////////////////////

    
    //Get Loan Leads by KAM ID
@PostMapping("/get-loanlead-by-kamId")
public ResponseEntity<List<LoanLeadEntity>> getLoanLeadByKamId(@RequestBody LoanleadKamIdRequest request) {
List<LoanLeadEntity> leads = loanLeadService.getLoanLeadByKamId(request.getKamId());
return ResponseEntity.ok(leads);
}




//Get Loan Leads by KAM ID and Date Range
@PostMapping("/get-loanlead-by-kam-date")
public ResponseEntity<List<LoanLeadEntity>> getLeadsByKamIdAndDateRange(@RequestBody LoanleadKamIdDateRequest request) {
try {
LocalDateTime start = LocalDateTime.parse(request.getStartDate());
LocalDateTime end = LocalDateTime.parse(request.getEndDate());
List<LoanLeadEntity> leads = loanLeadService.getLeadsByKamIdAndDateRange(request.getKamId(), start, end);
return ResponseEntity.ok(leads);
} catch (Exception e) {
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
}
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
    public ResponseEntity<List<LeadGenerationEntity>> getLeadsByKamIdAndDateRange(@RequestBody LeadGenerationRequestByDate request) {
        try {
            LocalDateTime start = LocalDateTime.parse(request.getStartDate());
            LocalDateTime end = LocalDateTime.parse(request.getEndDate());
            List<LeadGenerationEntity> leads = leadGenerationService.getLeadsByKamIdAndDateRange(request.getKamId(), start, end);
            return ResponseEntity.ok(leads);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body(Collections.emptyList());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.emptyList());
        }
    }
    
    
    
    
    
    ////////////////Merchant Lead Dedupe Mobile Number/////////////////////////
    
    
    
    @PostMapping("/dedupe-mobile")
    public MLeadDedupeResponse checkMobileNumber(@RequestBody MLeadDedupeRequest request) {
        return mleadDedupeService.checkMobileNumber(request);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    ////////////////////////////////////////Single API FOR LOAN LEAD///////////////////////////////////
    
    
    
    @PostMapping("/User-loan-lead")
    public ResponseEntity<UserLoanLeadResponse> saveUser(@RequestBody UserLoanLeadRequest request) {
        logger.info("Received request to save user details for mobile number: {}", request.getMobileNumber());
        UserLoanLeadResponse response = userLoanLeadService.saveUser(request);
        return ResponseEntity.ok(response);
    }
    
    
    
 // Fetch loan Leads by KAM ID (RequestBody)
    @PostMapping("/getoanlead-filter-by-kamid")
    public ResponseEntity<?> getLeadsByKamId(@RequestBody UserLoanLeadRequestByKamId request) {
        if (request.getKamId() == null) {
            return ResponseEntity.badRequest().body("KAM ID is required.");
        }
        List<UserLoanLeadEntity> leads = userLoanLeadService.getLeadsByKamId(request.getKamId());
        return ResponseEntity.ok(leads);
    }  
    
 // Fetch loan Leads by Date Range (RequestBody)
    @PostMapping("/get-loanlead-filter-by-date")
    public ResponseEntity<List<UserLoanLeadEntity>> getLeadsByKamIdAndDateRange(@RequestBody UserLoanLeadRequestByKamIdDate request) {
        try {
            LocalDateTime start = LocalDateTime.parse(request.getStartDate());
            LocalDateTime end = LocalDateTime.parse(request.getEndDate());
            List<UserLoanLeadEntity> leads = userLoanLeadService.getLeadsByKamIdAndDateRange(request.getKamId(), start, end);
            return ResponseEntity.ok(leads);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body(Collections.emptyList());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.emptyList());
        }
    }
    
    
    
    
   ////////////////////////////////////GetloanLead@Darshan///////////////////////////////////////////// 
    
    //Get Loan Leads by KAM ID
    @PostMapping("/getloanlead-by-kamId")
    public ResponseEntity<List<GetloanleadEntity>> getLoanLeadByKamId(@RequestBody GetloanleadkamidRequest request) {
    List<GetloanleadEntity> leads = getloanleadService.getLoanLeadByKamId(request.getKamId());
    return ResponseEntity.ok(leads);
    }

    

  //Get Loan Leads by KAM ID and Date Range
  @PostMapping("/getloanlead-by-kam-date")
  public ResponseEntity<List<LoanLeadEntity>> getLeadsByKamIdAndDateRange(@RequestBody GetloanleadkamiddateRequest request) {
  try {
  LocalDateTime start = LocalDateTime.parse(request.getStartDate());
  LocalDateTime end = LocalDateTime.parse(request.getEndDate());
  List<LoanLeadEntity> leads = loanLeadService.getLeadsByKamIdAndDateRange(request.getKamId(), start, end);
  return ResponseEntity.ok(leads);
  } catch (Exception e) {
  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
  }
  }
    
    
    
    
    
    
    
    
    

    
    
    
    
    
    
    
    
    
}
