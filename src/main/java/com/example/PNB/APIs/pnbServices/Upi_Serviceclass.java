package com.example.PNB.APIs.pnbServices;

import java.nio.charset.StandardCharsets;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import javax.validation.ConstraintViolationException;

import com.example.PNB.APIs.exceptions.MerchantNotFoundException;
import com.example.PNB.APIs.exceptions.QrNotFoundException;
import com.example.PNB.APIs.exceptions.TransactionAlreadyExistsException;


import java.time.LocalDate;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.example.PNB.APIs.PNBEntity.UpiMerchantRegEntity;
import com.example.PNB.APIs.PNBEntity.UpiTransactionEntity;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.example.PNB.APIs.PNBRepository.UpiMerchantRegRepository;
import com.example.PNB.APIs.PNBRepository.UpiTransactionRepository;
import com.example.PNB.APIs.PNBRepository.UserMasterRepository;
import com.example.PNB.APIs.dto.DecodedCallbackResponse;
import com.example.PNB.APIs.dto.DecodedCallbackResponse.CallbackData;
import com.example.PNB.APIs.dto.DecodedCallbackResponse.PaymentMode;
import com.example.PNB.APIs.dto.DisplayDynamicQrRequest;
import com.example.PNB.APIs.dto.DisplayDynamicQrResponse;
import com.example.PNB.APIs.dto.DisplayStaticQRRequest;
import com.example.PNB.APIs.dto.DisplayStaticQRResponse;
import com.example.PNB.APIs.dto.DynamicPaymentStatusResponse;
import com.example.PNB.APIs.dto.DynamicQrInitRequest;
import com.example.PNB.APIs.dto.DynamicQrInitResponse;
import com.example.PNB.APIs.dto.GetAllRegisteredMerchantsResponse;
import com.example.PNB.APIs.dto.UpiCallbackDecodedData;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegResponse;
import com.example.PNB.APIs.dto.UpiStaticQRRequest;
import com.example.PNB.APIs.dto.UpiStaticQRResponse;
import com.example.PNB.APIs.dto.UpiStaticQRResponse.StaticQrData;
import com.example.PNB.APIs.dto.UpiStaticQrActionResponse;
import com.example.PNB.APIs.dto.UpiStatusCheckResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


@Service
@Transactional
public class Upi_Serviceclass {
	
	private static final Logger logger = LogManager.getLogger(Upi_Serviceclass.class);

    private final UpiMerchantRegRepository upiMerchantRegRepository;
    private final UserMasterRepository userMasterRepository;
    private final UpiTransactionRepository upiTransactionRepository;
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public Upi_Serviceclass(
    		UpiMerchantRegRepository upiMerchantRegRepository,
    		UserMasterRepository userMasterRepository,
    		UpiTransactionRepository upiTransactionRepository,
    		RestTemplate restTemplate,
    		ObjectMapper objectMapper) {
    	
        this.upiMerchantRegRepository = upiMerchantRegRepository;
        this.userMasterRepository = userMasterRepository;
        this.upiTransactionRepository = upiTransactionRepository;
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    
    
    //////////////////////////////////Mobile no verify service class for Merchant Registration///////////////////////
    
    public UpiMerchantVerifyRegResponse registerMerchant(UpiMerchantVerifyRegRequest request) {
        
    	LocalDateTime timestamp = LocalDateTime.now();
    	
    	// Step 1: Check if mobile exists in user_master
        Optional<UserMasterEntity> optionalUser = userMasterRepository.findByMobileNo(request.getMobileNo());

        if (optionalUser.isEmpty()) {
            // Return response if user not found
            return new UpiMerchantVerifyRegResponse(
                "User not found",
                null,
                null,
                null,
                null,
                request.getMobileNo(),
                null,
                0,
                timestamp
            );
        }
        UserMasterEntity user = optionalUser.get();
        
     // Step 2: Check if merchant already registered
        Optional<UpiMerchantRegEntity> existingMerchantOpt = upiMerchantRegRepository.findByMobilenumber(user);

        if (existingMerchantOpt.isPresent()) {
            UpiMerchantRegEntity existingMerchant = existingMerchantOpt.get();

            return new UpiMerchantVerifyRegResponse(
                "User already registered",
                existingMerchant.getMerchantId(),
                existingMerchant.getTerminalId(),
                existingMerchant.getStoreId(),
                user.getUserName(),
                user.getMobileNo(),
                user.getUserid(),
                1,
                timestamp
            );
        }
    	
        UpiMerchantRegEntity merchant = new UpiMerchantRegEntity();

        merchant.setMobilenumber(user);
        merchant.setUserid(user.getUserid()); 
        
        merchant.setEmailId(user.getEmailId());
        merchant.setUserName(user.getUserName());
       // merchant.setMerchantFirstName("Merchant");  // You can set proper name if available
        //merchant.setMerchantLastName("Name");
        merchant.setKycStatus("COMPLETED");
        merchant.setMerchantId("BANK" + request.getMobileNo());
        merchant.setRegestrationDate(LocalDate.now());
        merchant.setMerchentStatus("ACTIVE");
        merchant.setUpiType("STATIC");

        merchant.setVirtualId("hardcoded_virtual_id@upi");
        merchant.setUpiVirtualId("hardcoded_upi_virtual_id@upi");

        merchant.setAmountRestrictionType("NONE");
        
        String storeId = "RPSUPI" + request.getMobileNo() + "SQR";
        String terminalId = "RPS" + (Year.now().getValue() % 100) + "UPI" + request.getMobileNo() + "SRQR";

        merchant.setStoreId(storeId);
        merchant.setTerminalId(terminalId);

        merchant.setActiveEndDate(LocalDate.now().plusYears(1));
        merchant.setTimestamp(LocalDateTime.now());
        merchant.setStatus("REGISTERED");

        merchant.setAccountType(user.getAccountType());
        merchant.setAccountNo(user.getAccountNo());
        merchant.setIfscCode(user.getIfscCode());

        upiMerchantRegRepository.save(merchant);

        //return new UpiMerchantVerifyRegResponse("Merchant registered successfully", user, merchant); //////////Getting all Response
        
        return new UpiMerchantVerifyRegResponse(
                "Merchant Created successfully",
                
                merchant.getTerminalId(),
                merchant.getMerchantId(),
                merchant.getStoreId(),
                merchant.getUserName(),
                user.getMobileNo(),          // from UserMasterEntity
                user.getUserid(),
                1,
                LocalDateTime.now()
                
        );
        
    }
  
 // Fetch all registered merchants
  
    public Page<GetAllRegisteredMerchantsResponse> getAllRegisteredMerchants(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<UpiMerchantRegEntity> merchantPage = upiMerchantRegRepository.findAll(pageable);

        return merchantPage.map(merchant -> {
            GetAllRegisteredMerchantsResponse response = new GetAllRegisteredMerchantsResponse();
            response.setId(merchant.getId());
            response.setUserName(merchant.getUserName());
            response.setStoreId(merchant.getStoreId());
            response.setTerminalId(merchant.getTerminalId());
            response.setMerchantId(merchant.getMerchantId());
            response.setStatus(merchant.getStatus());
            response.setMobileNumber(merchant.getMobilenumber().getMobileNo());
            response.setUserId(merchant.getMobilenumber().getUserid());
            return response;
        });
    }
  
    
    /////////////////////////GENERATE STATIC QR CODE SERVICE CLASS CODE/////////////////
    
    
    private final String saltKey = "your_salt_key"; // From third-party provider
    private final String saltIndex = "1"; // example
    //private final String qrUrl = "https://mercury-uat.pe.com/enterprise-sandbox/v1/sqr";
    private final String qrUrl = "https://mercury-uat.phonepe.com/enterprise-sandbox/v1/sqr";
 
    @Transactional
    public UpiStaticQRResponse createStaticQr(UpiStaticQRRequest request) throws JsonProcessingException {
        // 1. Validate merchant exists - using both merchantId and storeId for precise matching
        UpiMerchantRegEntity merchant = upiMerchantRegRepository.findByMerchantIdAndStoreId(
                request.getMerchantId(), 
                request.getStoreId()
            )
            .orElseThrow(() -> new RuntimeException(
                "Merchant not found with merchantId: " + request.getMerchantId() + 
                " and storeId: " + request.getStoreId()
            ));

        // 2. Verify merchant is in valid state for QR generation
        if (!"ACTIVE".equals(merchant.getMerchentStatus())) {
            throw new RuntimeException("Merchant is not in ACTIVE state");
        }

        // 3. Create payload
        Map<String, Object> payloadMap = new LinkedHashMap<>();
        payloadMap.put("merchantId", request.getMerchantId());
        payloadMap.put("storeId", request.getStoreId());
        payloadMap.put("orderId", request.getOrderId());
        payloadMap.put("amountRestrictionType", request.getAmountRestrictionType());
        payloadMap.put("activeTill", request.getActiveTill());
        
        if(request.getMessage() != null) {
            payloadMap.put("message", request.getMessage());
        }

        // 4. Convert to base64 payload
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        String payloadJson = objectMapper.writeValueAsString(payloadMap);
        String base64Payload = Base64.getEncoder().encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));

        // 5. Create X-VERIFY header
        String verifyString = base64Payload + "/v1/sqr" + saltKey;
        String sha256Hash = DigestUtils.sha256Hex(verifyString);
        String xVerifyHeader = sha256Hash + "###" + saltIndex;

        // 6. Prepare request headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerifyHeader);
        headers.set("X-MERCHANT-ID", request.getMerchantId());

        // 7. Prepare request entity
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("request", base64Payload);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

        // 8. Make API call
        try {
            ResponseEntity<UpiStaticQRResponse> response = restTemplate.exchange(
                    qrUrl,
                    HttpMethod.POST,
                    entity,
                    UpiStaticQRResponse.class
            );

            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("PhonePe API returned invalid response");
            }

            UpiStaticQRResponse responseBody = response.getBody();
            
            // 9. Update and save merchant entity
            updateMerchantWithQrData(merchant, request, responseBody);
            
            return responseBody;
            
        } catch (ResourceAccessException e) {
            logger.error("Network error calling PhonePe API", e);
            throw new RuntimeException("Failed to connect to PhonePe API");
        } catch (HttpClientErrorException e) {
            logger.error("PhonePe API error: {}", e.getResponseBodyAsString());
            throw new RuntimeException("PhonePe API request failed");
        } catch (Exception e) {
            logger.error("Error creating static QR", e);
            throw new RuntimeException("Failed to create static QR");
        }
    }

    private void updateMerchantWithQrData(UpiMerchantRegEntity merchant, 
                                        UpiStaticQRRequest request,
                                        UpiStaticQRResponse response) {
        // Set basic fields
        merchant.setOrderId(request.getOrderId());
        merchant.setQrMessage(request.getMessage());
        merchant.setAmountRestrictionType(request.getAmountRestrictionType());
        merchant.setActiveTill(request.getActiveTill());
        
        // Set status fields
        merchant.setMerchentStatus("QR_ACTIVE");
        merchant.setStatus("QR_ACTIVE");
        merchant.setUpiType("STATIC");
        merchant.setUpdatedAt(LocalDateTime.now());

        // Set QR-specific fields from response
        if (response.getData() != null) {
            StaticQrData data = response.getData();
            merchant.setStaticQrCodeId(data.getStaticQrCodeId());
            merchant.setSqrIntent(data.getSqrIntend());
            merchant.setSourceType(data.getSourceType());
            merchant.setState(data.getState());
        }

        // Ensure required fields are set
        if (merchant.getCreatedAt() == null) {
            merchant.setCreatedAt(LocalDateTime.now());
        }

        // Explicit save - though @Transactional should handle it
        upiMerchantRegRepository.saveAndFlush(merchant);
    }


        
 //////////////////////////////////ENABLE & DISABLE STATIC QR API SERVICE CODE///////////////////////////
   
    private final String baseQrUrl = "https://mercury-uat.pe.com/enterprise-sandbox/v1/sqr";

    public UpiStaticQrActionResponse updateStaticQrStatus(String merchantId, String staticQrCodeId, boolean enable) {
        String action = enable ? "enable" : "disable";
        String url = String.format("%s/%s/%s/%s", baseQrUrl, merchantId, staticQrCodeId, action);
        String verifyPath = String.format("/v1/sqr/%s/%s/%s", merchantId, staticQrCodeId, action);
        String shaString = verifyPath + saltKey;
        String xVerify = DigestUtils.sha256Hex(shaString) + "###" + saltIndex;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerify);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<UpiStaticQrActionResponse> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                entity,
                UpiStaticQrActionResponse.class
        );

        UpiStaticQrActionResponse body = response.getBody();
        if (body == null || !body.isSuccess()) {
            throw new RuntimeException("Failed to update QR status");
        }

        // Update local DB status
        upiMerchantRegRepository.findBystaticQrCodeIdAndMerchantId(staticQrCodeId, merchantId)
                .ifPresent(txn -> {
                    txn.setStatus(enable ? "ENABLED" : "DISABLED");
                    txn.setUpdatedAt(LocalDateTime.now());
                    upiMerchantRegRepository.save(txn);
                });

        return body;
    }
    
    
    
    ///////////////////////////////////DISPLAY STATIC QR API SERVICE CLASS CODE//////////////////////////
    
    public DisplayStaticQRResponse getStaticQrDetails(DisplayStaticQRRequest request) {
        Optional<UpiMerchantRegEntity> optionalMerchant = upiMerchantRegRepository
            .findByMobileNo(request.getMobileNo());

        
     // Case 1: Merchant not registered
        if (!optionalMerchant.isPresent()) {
            return new DisplayStaticQRResponse(
                null,
                null,
                request.getMobileNo(),
                null,
                null,
                "Merchant is not registered, contact our SM", // Message updated
                null,
                null,
                null,
                null,
                "NOT REGISTERED",
                null,
                0,
                LocalDateTime.now()
            );
        }
 
        UpiMerchantRegEntity merchant = optionalMerchant.get();

        // ✅ Case 2: Registered, but QR not generated
        if (merchant.getSqrIntent() == null || merchant.getSqrIntent().isEmpty()) {
            return new DisplayStaticQRResponse(
                null,
                merchant.getMerchantId(),
                merchant.getMobilenumber().getMobileNo(),
                merchant.getStaticQrCodeId(),
                merchant.getUpiType(),
                "Please wait, SQR UPI registration under process", // ✅ Updated message
                merchant.getStoreId(),
                merchant.getTerminalId(),
                null, // sqrIntent is null
                merchant.getAmountRestrictionType(),
                "REGISTERED", // <-- case 2 status
                merchant.getTimestamp(),
                0,
                LocalDateTime.now()
            );
        }

        // ✅ Case3: Registered and QR generated
        return new DisplayStaticQRResponse(
            null,
            merchant.getMerchantId(),
            merchant.getMobilenumber().getMobileNo(),
            merchant.getStaticQrCodeId(),
            merchant.getUpiType(),
            "Static QR found",
            merchant.getStoreId(),
            merchant.getTerminalId(),
            merchant.getSqrIntent(),
            merchant.getAmountRestrictionType(),
            "COMPLETED", // <-- case 3 status
            merchant.getTimestamp(),
            1,
            LocalDateTime.now()
        );
    }



   
    //////////////////////////////////CHECK STATIC QR TRANSACTION API SERVICE CODE////////////////////////

    private final String baseUrl = "https://mercury-uat.pe.com/enterprise-sandbox";

    public UpiStatusCheckResponse checkStatus(String merchantId, String tranxId) {
        String path = "/v3/transaction/" + merchantId + "/" + tranxId + "/status";
        String url = baseUrl + path;
        String xVerify = generateXVerify(path);
        
    
    
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("X-VERIFY", xVerify);
        headers.set("X-PROVIDER-ID", "your-provider-id");

        HttpEntity<String> entity = new HttpEntity<>(headers);
        
        		
        ResponseEntity<JsonNode> response = new RestTemplate().exchange(url, HttpMethod.GET, entity, JsonNode.class);
        JsonNode body = response.getBody();
        
        
        if (body == null) {
            return new UpiStatusCheckResponse(false, "RESPONSE_NULL", "No response from server", null);
        }


        boolean success = body.get("success").asBoolean();
        String code = body.get("code").asText();
        String message = body.get("message").asText();
        JsonNode dataNode = body.get("data");

        if (!success || dataNode == null) {
            UpiStatusCheckResponse.StatusData failedData = new UpiStatusCheckResponse.StatusData();

            failedData.setMerchantId(merchantId);
            failedData.setTranxId(tranxId);
            failedData.setProviderReferenceId(dataNode != null && dataNode.has("providerReferenceId") ? dataNode.get("providerReferenceId").asText() : null);
            failedData.setAmount(dataNode != null && dataNode.has("amount") ? dataNode.get("amount").asLong() : null);
            failedData.setPaymentState(dataNode != null && dataNode.has("paymentState") ? dataNode.get("paymentState").asText() : null);
            failedData.setMerchantOrderId(dataNode != null && dataNode.has("merchantOrderId") ? dataNode.get("merchantOrderId").asText() : null);
            failedData.setPayResponseCode(dataNode != null && dataNode.has("payResponseCode") ? dataNode.get("payResponseCode").asText() : null);

            return new UpiStatusCheckResponse(false, code, message, failedData);
        }

        String payStatus = dataNode.get("paymentState").asText();
        String utr = null;
        if (dataNode.has("paymentModes") && dataNode.get("paymentModes").isArray()) {
            JsonNode mode = dataNode.get("paymentModes").get(0);
            utr = mode.has("utr") ? mode.get("utr").asText() : null;
        }

     // Fix: make utr final for lambda use
        final String finalUtr = utr;
        
        
        // Update DB
        upiTransactionRepository.findByTranxIdAndMerchantId(tranxId, merchantId)
                .ifPresent(txn -> {
                    txn.setPaymentStatus(payStatus);
                    txn.setPaymentRefId(dataNode.get("providerReferenceId").asText());
                    txn.setUtr(finalUtr); // ✅ fixed usage
                    txn.setPaymentResponseCode(dataNode.get("payResponseCode").asText());
                    txn.setUpdatedAt(LocalDateTime.now());
                    upiTransactionRepository.save(txn);
                });

        // `1Optional wait message
        String waitTimeMsg = "PENDING".equalsIgnoreCase(payStatus)
                ? "Payment is in progress, please check again shortly."
                : null;

        // Optional transaction context
        UpiStatusCheckResponse.TransactionContext ctx = null;
        if (dataNode.has("transactionContext")) {
            JsonNode ctxNode = dataNode.get("transactionContext");
            ctx = new UpiStatusCheckResponse.TransactionContext(
                    ctxNode.has("storeId") ? ctxNode.get("storeId").asText() : null,
                    ctxNode.has("terminalId") ? ctxNode.get("terminalId").asText() : null
            );
        }
        
        Long amount = dataNode.get("amount").asLong() / 100;

        UpiStatusCheckResponse.StatusData statusData = new UpiStatusCheckResponse.StatusData(
            dataNode.get("tranxId").asText(),
            dataNode.get("merchantId").asText(),
            dataNode.get("providerReferenceId").asText(),
            amount,
            payStatus,
            dataNode.get("payResponseCode").asText(),
            null, // merchantOrderId, pass null or actual value if available
            utr,
            waitTimeMsg,
            ctx
        );


        return new UpiStatusCheckResponse(true, code, message, statusData);
    }

    private String generateXVerify(String path) {
        String raw = path + saltKey;
        String hash = DigestUtils.sha256Hex(raw);
        return hash + "###" + saltIndex;
    }
    
   
    //////////////////////////////CALL BACK API FOR STATIC QR SERVICE CODE////////////////////////////
    
    public UpiCallbackDecodedData handleStaticQrCallback(String base64Response, String xVerifyHeader) {
        UpiCallbackDecodedData response = new UpiCallbackDecodedData();
        try {
            // Decode Base64 JSON
            String decodedJson = new String(Base64.getDecoder().decode(base64Response), StandardCharsets.UTF_8);
            ObjectMapper objectMapper = new ObjectMapper();

            // Convert JSON to DTO
            UpiCallbackDecodedData callbackData = objectMapper.readValue(decodedJson, UpiCallbackDecodedData.class);

            String txnId = callbackData.getData().getTranxId();

            UpiTransactionEntity txn = upiTransactionRepository.findByTranxId(txnId)
                    .orElse(new UpiTransactionEntity());

            txn.setTranxId(txnId);
            txn.setStatus(callbackData.getData().getPaymentState());
            txn.setPaymentStatus(callbackData.getData().getPaymentState());
            txn.setPaymentResponseCode(callbackData.getData().getPayResponseCode());
            txn.setProviderReferenceId(callbackData.getData().getProviderReferenceId());
            txn.setUpdatedAt(LocalDateTime.now());

            if (callbackData.getData().getPaymentModes() != null && !callbackData.getData().getPaymentModes().isEmpty()) {
                UpiCallbackDecodedData.PaymentMode paymentMode = callbackData.getData().getPaymentModes().get(0);
                txn.setPaymentMode(paymentMode.getMode());
                txn.setPaymentModeAmount(paymentMode.getAmount() != null ? paymentMode.getAmount().toString() : null);
                txn.setUtr(paymentMode.getUtr());
            }

            if (callbackData.getData().getTransactionContext() != null) {
                txn.setStoreId(callbackData.getData().getTransactionContext().getStoreId());
                txn.setTerminalId(callbackData.getData().getTransactionContext().getTerminalId());
            }

            upiTransactionRepository.save(txn);

            callbackData.setSuccess(true); // ✅ Important
            return callbackData;

        } catch (Exception e) {
            response.setSuccess(false);
            response.setCode("STATIC_QR_ERROR");
            response.setMessage("Exception: " + e.getMessage());
            response.setData(new UpiCallbackDecodedData.CallbackData());
            return response;
        }
    }
    
    
    
    
    
    
/////////////////////////////////////////RPS UPI DYNAMIC QR API SERVICE CLASS CODE/////////////////////////////////
////////////////////////////////////////CREATE DYNAMIC QR API SERVICE CLASS CODE//////////////////////////////////    
    

    
    
    //private final String saltKey = "your_salt_key"; // From third-party provider
    //private final String saltIndex = "1"; // example
    //private final String PHONEPE_API_URL = "https://mercury-t2.phonepe.com/v3/qr/init";
    //private final String callbackUrl = "https://mercury-uat.phonepe.com/enterprise-sandbox/v3/qr/init"; // Replace with actual callback URL
      private final String callbackUrl = "https://indiapay.rupenet.com/uatapi/ppupi/DQRResponseCallback";
    
    
    
    @Transactional
    public DynamicQrInitResponse createDynamicQR(DynamicQrInitRequest req) throws Exception {
        // Validate required fields
    	if (req.getStoreId() == null || req.getTranxId() == null || req.getAmount() == null) {
            throw new IllegalArgumentException("Missing required fields (storeId, tranxId, or amount)");
        }

     // Fetch merchant details by storeId
        UpiMerchantRegEntity merchant = upiMerchantRegRepository.findByStoreId(req.getStoreId())
            .orElseThrow(() -> new MerchantNotFoundException("Merchant not found with store ID: " + req.getStoreId()));
        
        // Prepare PhonePe request payload
        Map<String, Object> requestMap = new LinkedHashMap<>();
        requestMap.put("merchantId", req.getMerchantId());
        requestMap.put("merchantTransactionId", req.getTranxId());
        requestMap.put("merchantOrderId", req.getMerchantOrderId());
        requestMap.put("amount", req.getAmount());
        requestMap.put("storeId", req.getStoreId());
        requestMap.put("terminalId", req.getTerminalId());
        requestMap.put("expiresIn", req.getExpiresIn() != null ? req.getExpiresIn() : 300); // default 300 seconds
        requestMap.put("message", req.getMessage() != null ? req.getMessage() : "Payment request");
        
        if (req.getGstBreakup() != null) {
            requestMap.put("gstBreakup", req.getGstBreakup());
        }
        
        if (req.getInvoiceDetails() != null) {
            requestMap.put("invoiceDetails", req.getInvoiceDetails());
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        String jsonPayload = mapper.writeValueAsString(requestMap);
        String base64Payload = Base64.getEncoder().encodeToString(jsonPayload.getBytes(StandardCharsets.UTF_8));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", generateXVerify(base64Payload)); // Ensure this method is implemented
        headers.set("X-CALL-MODE", "POST");
        headers.set("X-CALLBACK-URL", callbackUrl);

        Map<String, String> wrapper = Map.of("request", base64Payload);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(wrapper, headers);

        String qrString = null;
        String status = "PENDING";
        String providerRefId = null;
        String errorMessage = null;

        try {
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> apiResponse = restTemplate.postForEntity(callbackUrl, entity, String.class);

            if (apiResponse.getStatusCode().is2xxSuccessful()) {
                JsonNode responseNode = mapper.readTree(apiResponse.getBody());
                if (responseNode.path("success").asBoolean()) {
                    status = "SUCCESS";
                    qrString = responseNode.path("data").path("qrString").asText();
                    providerRefId = responseNode.path("data").path("providerReferenceId").asText();
                } else {
                    status = "FAILED";
                    errorMessage = responseNode.path("message").asText();
                    throw new RuntimeException("PhonePe API error: " + errorMessage);
                }
            } else {
                status = "FAILED";
                errorMessage = "PhonePe API returned: " + apiResponse.getStatusCode();
                throw new RuntimeException(errorMessage);
            }
        } catch (Exception ex) {
            status = "FAILED";
            errorMessage = ex.getMessage();
            logger.error("PhonePe API call failed", ex);
        }

        // Save to DB
        UpiTransactionEntity txn = new UpiTransactionEntity();
        txn.setMerchant(merchant); 
        
        txn.setMerchantId(req.getMerchantId()); // Set from merchant entity
        txn.setTranxId(req.getTranxId());
        txn.setMerchentOrderId(req.getMerchantOrderId());
        txn.setAmount(req.getAmount());
        txn.setStatus(status);
        txn.setUserid(merchant.getUserid().intValue());
        txn.setDynamicQr(qrString != null ? qrString : "N/A");
        txn.setProviderReferenceId(providerRefId);
        txn.setQrType("DYNAMIC");
        txn.setTerminalId(req.getTerminalId());
        txn.setMobilenumber(merchant.getMobilenumber().getMobileNo());
        
        // Set invoice details if available
        if (req.getInvoiceDetails() != null) {
            txn.setInvoiceNumber(req.getInvoiceDetails().getInvoiceNumber());
            txn.setInvoiceDate(req.getInvoiceDetails().getInvoiceDate());
            txn.setInvoiceName(req.getInvoiceDetails().getInvoiceName());
        }

        // Set GST details if available
        if (req.getGstBreakup() != null) {
            txn.setGst(req.getGstBreakup().getGst());
            txn.setCgst(req.getGstBreakup().getCgst());
            txn.setSgst(req.getGstBreakup().getSgst());
            txn.setIgst(req.getGstBreakup().getIgst());
            txn.setGstIncentive(req.getGstBreakup().getGstIncentive());
            txn.setGstPercentage(req.getGstBreakup().getGstPercentage());
        }

        txn.setCreatedAt(LocalDateTime.now());
        txn.setUpdatedAt(LocalDateTime.now());

        //upiTransactionRepository.save(txn);
        
     // INSERT THIS TRY-CATCH HERE:
        try {
            upiTransactionRepository.save(txn);
        } catch (DataIntegrityViolationException ex) {
            if (ex.getCause() instanceof ConstraintViolationException ||
                (ex.getMessage() != null && ex.getMessage().contains("unique_tranx_id"))) {
                throw new TransactionAlreadyExistsException("Transaction ID already exists: " + req.getTranxId());
            }
            throw ex;
        }

        // Prepare response
        DynamicQrInitResponse response = new DynamicQrInitResponse();
        response.setSuccess("SUCCESS".equals(status));
        response.setCode("SUCCESS".equals(status) ? "SUCCESS" : "FAILED");
        response.setMessage("SUCCESS".equals(status) ? 
            "Your request has been successfully completed." : 
            (errorMessage != null ? errorMessage : "QR code generation failed"));
        
        // Create and populate Data object
        DynamicQrInitResponse.Data responseData = new DynamicQrInitResponse.Data();
        responseData.setMerchantId(req.getMerchantId());
        responseData.setTranxId(req.getTranxId());
        responseData.setAmount(req.getAmount());
        responseData.setQrString(qrString);
        
        // Add additional fields from the API response if needed
        response.setData(responseData);

        return response;
    }

    
    
    
   
    
    //////////////////////////////Check Dynamic QR Payment Status Service Code//////////////////////////
  
    public DynamicPaymentStatusResponse checkDynamicQrStatus(String merchantId, String tranxId) throws Exception {
        String path = "/v3/transaction/" + merchantId + "/" + tranxId + "/status";
        String url = baseUrl + path;
        String xVerify = generateXVerify(path);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerify);
        headers.set("X-PROVIDER-ID", "your-provider-id");

        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class);
        JsonNode body = response.getBody();

        if (body == null || !body.has("data")) {
            throw new IllegalStateException("No data received from PhonePe");
        }

        JsonNode data = body.get("data");

        String payStatus = data.path("paymentState").asText(null);
        String responseCode = data.path("payResponseCode").asText(null);
        String providerRefId = data.path("providerReferenceId").asText(null);
        String paymentMode = null;
        String paymentModeAmount = null;
        String utr = null;

        JsonNode modes = data.path("paymentModes");
        if (modes.isArray() && modes.size() > 0) {
            JsonNode mode = modes.get(0);
            paymentMode = mode.path("mode").asText(null);
            paymentModeAmount = mode.path("amount").asText(null);
            utr = mode.path("utr").asText(null);
        }

        // Update DB
        Optional<UpiTransactionEntity> optionalTxn =
                upiTransactionRepository.findByTranxIdAndMerchantId(tranxId, merchantId);

        if (optionalTxn.isPresent()) {
            UpiTransactionEntity txn = optionalTxn.get();
            txn.setPaymentStatus(payStatus);
            txn.setPaymentResponseCode(responseCode);
            txn.setProviderReferenceId(providerRefId);
            txn.setPaymentMode(paymentMode);
            txn.setPaymentModeAmount(paymentModeAmount);
            txn.setUtr(utr);
            txn.setUpdatedAt(LocalDateTime.now());
            upiTransactionRepository.save(txn);
        }


        Long amount = data.path("amount").asLong(0) / 100;

        return new DynamicPaymentStatusResponse(
                tranxId,
                merchantId,
                amount,
                payStatus,
                responseCode,
                paymentMode,
                utr,
                providerRefId,
                body.path("message").asText("Status fetched")
        );
    }

    


////////////////////////////////////Dynamic QR Call Back API Service class///////////////////////////////////
    
    
    public DecodedCallbackResponse handleCallback1(String base64Response, String xVerifyHeader) {
        try {
            // Verify the X-VERIFY header first
            if (!verifyXVerifyHeader(base64Response, xVerifyHeader)) {
                throw new SecurityException("Invalid X-VERIFY header");
            }

            // Clean the base64 string if needed
            String cleanBase64 = base64Response.replaceAll("\\s", "");
            
            // Decode Base64
            byte[] decodedBytes = Base64.getDecoder().decode(cleanBase64);
            String decodedJson = new String(decodedBytes, StandardCharsets.UTF_8);
            
            // Remove any unexpected characters
            decodedJson = decodedJson.trim();
            if (decodedJson.startsWith("\"") && decodedJson.endsWith("\"")) {
                decodedJson = decodedJson.substring(1, decodedJson.length() - 1);
            }

            // Map JSON to DTO
            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            
            DecodedCallbackResponse decodedCallback = mapper.readValue(decodedJson, DecodedCallbackResponse.class);
            
            if (decodedCallback.getData() == null) {
                throw new RuntimeException("Callback data is null");
            }

            String txnId = decodedCallback.getData().getTranxId();
            if (txnId == null || txnId.isEmpty()) {
                throw new RuntimeException("Transaction ID is missing in callback");
            }

            // Fetch or create entity
            UpiTransactionEntity txn = upiTransactionRepository.findByTranxId(txnId)
                    .orElse(new UpiTransactionEntity());

            // Update transaction entity
            updateTransactionEntity(txn, decodedCallback);

            upiTransactionRepository.save(txn);

            return decodedCallback;

        } catch (Exception ex) {
            logger.error("Error processing callback", ex);
            return createErrorResponse(ex);
        }
    }

    private void updateTransactionEntity(UpiTransactionEntity txn, DecodedCallbackResponse callback) {
        CallbackData data = callback.getData();
        
        txn.setTranxId(data.getTranxId());
        txn.setMerchantId(data.getMerchantId());
        txn.setStatus(data.getPaymentState());
        txn.setPaymentStatus(data.getPaymentState());
        txn.setPaymentResponseCode(data.getPayResponseCode());
        txn.setProviderReferenceId(data.getProviderReferenceId());
        txn.setAmount(data.getAmount());
        txn.setUpdatedAt(LocalDateTime.now());

        if (data.getPaymentModes() != null && !data.getPaymentModes().isEmpty()) {
            PaymentMode paymentMode = data.getPaymentModes().get(0);
            txn.setPaymentMode(paymentMode.getMode());
            txn.setPaymentModeAmount(paymentMode.getAmount() != null ? paymentMode.getAmount().toString() : null);
            txn.setUtr(paymentMode.getUtr());
        }

        if (data.getTransactionContext() != null) {
            txn.setStoreId(data.getTransactionContext().getStoreId());
            txn.setTerminalId(data.getTransactionContext().getTerminalId());
            //txn.setQrCodeId(data.getTransactionContext().getQrCodeId());
            txn.setQrString(data.getTransactionContext().getQrString());
            txn.setMerchentOrderId(data.getTransactionContext().getMerchantOrderId());
        }
    }

    private DecodedCallbackResponse createErrorResponse(Exception ex) {
        DecodedCallbackResponse errorResponse = new DecodedCallbackResponse();
        errorResponse.setSuccess(false);
        errorResponse.setCode("PAYMENT_ERROR");
        errorResponse.setMessage(ex.getMessage());
        
        // Initialize empty data object
        CallbackData errorData = new CallbackData();
        errorResponse.setData(errorData);
        
        return errorResponse;
    }

    private boolean verifyXVerifyHeader(String payload, String xVerifyHeader) {
        // Implement your verification logic here
        // Compare generated hash with xVerifyHeader
        return true; // For testing, implement proper verification
    }
    
    
    
    
//////////////////////////////////////////////DISPLAY DYNAMIC QR SERVICE CLASS CODE//////////////////////////////
    
    @Transactional
    public DisplayDynamicQrResponse displayDynamicQr1(DisplayDynamicQrRequest request) {
        try {
            // Validate request
            if (request == null || request.getUserId() == null || 
                request.getMobilenumber() == null || request.getAmount() == null) {
                return new DisplayDynamicQrResponse(false, "VALIDATION_ERROR", 
                    "Required fields are missing", null, "INVALID_REQUEST");
            }

            // Generate dynamic QR string
            String newQrString = String.format("upi://pay?pa=merchant@upi&pn=MerchantName&am=%d&cu=INR", 
                    request.getAmount());

            // Lookup merchant - using findFirst to avoid NonUniqueResultException
            UpiTransactionEntity merchant = upiTransactionRepository.findFirstByUserid(request.getUserId())
                    .orElseThrow(() -> new QrNotFoundException("Unable to create Dynamic QR For this User"));

            // Create and save transaction
            UpiTransactionEntity transaction = new UpiTransactionEntity();
            transaction.setUserid(request.getUserId());
            transaction.setMobilenumber(request.getMobilenumber());
            transaction.setAmount(request.getAmount());
            transaction.setInvoiceNumber(request.getInvoiceNumber());
            transaction.setQrString(newQrString);
            transaction.setDynamicQr(Base64.getEncoder().encodeToString(newQrString.getBytes(StandardCharsets.UTF_8)));
            transaction.setMerchantId(merchant.getMerchantId());
            transaction.setMerchant(merchant.getMerchant());
            transaction.setStatus("COMPLETED"); // Setting status as COMPLETED for successful cases
                
            UpiTransactionEntity savedTransaction = upiTransactionRepository.save(transaction);

            // Build response
            DisplayDynamicQrResponse.Data data = new DisplayDynamicQrResponse.Data();
            data.setQrString(savedTransaction.getQrString());
            data.setDynamicQr(savedTransaction.getDynamicQr());
            data.setMerchantId(savedTransaction.getMerchantId());
            data.setMobilenumber(savedTransaction.getMobilenumber());
            data.setUserId(savedTransaction.getUserid());
            data.setStoreId(merchant.getStoreId());
            data.setAmount(savedTransaction.getAmount());
            data.setInvoiceNumber(savedTransaction.getInvoiceNumber());
            data.setExpiresIn(180);
            data.setStatus("COMPLETED"); // Adding status to response data

            return new DisplayDynamicQrResponse(true, "SUCCESS", 
                "Dynamic QR generated successfully", data, "COMPLETED");

        } catch (QrNotFoundException ex) {
            logger.error("QR not found: {}", ex.getMessage(), ex);
            return new DisplayDynamicQrResponse(false, "QR_NOT_FOUND", 
                ex.getMessage(), null, "Not Registered for DQR UPI. Please Contact our SM");
        } catch (IllegalArgumentException ex) {
            logger.error("Validation error: {}", ex.getMessage(), ex);
            return new DisplayDynamicQrResponse(false, "VALIDATION_ERROR", 
                ex.getMessage(), null, "INVALID_REQUEST");
        } catch (Exception ex) {
            logger.error("Unexpected error: {}", ex.getMessage(), ex);
            return new DisplayDynamicQrResponse(false, "SERVER_ERROR", 
                "Failed to generate dynamic QR: " + ex.getMessage(), null, "FAILED");
        }
    }


    
    
    
    
    
    

}