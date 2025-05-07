package com.example.PNB.APIs.pnbServices;

import java.math.BigDecimal;




import java.nio.charset.StandardCharsets;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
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

import org.springframework.web.client.RestTemplate;

import com.example.PNB.APIs.PNBEntity.UpiMerchantRegEntity;
import com.example.PNB.APIs.PNBEntity.UpiTransactionEntity;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.example.PNB.APIs.PNBRepository.UpiMerchantRegRepository;
import com.example.PNB.APIs.PNBRepository.UpiTransactionRepository;
import com.example.PNB.APIs.PNBRepository.UserMasterRepository;
import com.example.PNB.APIs.Utility.Base64Util;
import com.example.PNB.APIs.Utility.SignatureUtil;
import com.example.PNB.APIs.dto.DisplayStaticQRRequest;
import com.example.PNB.APIs.dto.DisplayStaticQRResponse;
import com.example.PNB.APIs.dto.GetAllRegisteredMerchantsResponse;
import com.example.PNB.APIs.dto.UpiCallbackDecodedData;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegResponse;
import com.example.PNB.APIs.dto.UpiStaticQRRequest;
import com.example.PNB.APIs.dto.UpiStaticQRResponse;
import com.example.PNB.APIs.dto.UpiStaticQrActionResponse;
import com.example.PNB.APIs.dto.UpiStatusCheckResponse;
import com.example.PNB.APIs.exceptions.MerchantAlreadyRegisteredException;
import com.example.PNB.APIs.exceptions.UserNotFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class Upi_Serviceclass {
	
	private static final Logger logger = LogManager.getLogger(Upi_Serviceclass.class);

    private final UpiMerchantRegRepository upiMerchantRegRepository;
    private final UserMasterRepository userMasterRepository;
    private final UpiTransactionRepository upiTransactionRepository;
    private final RestTemplate restTemplate;

    @Autowired
    public Upi_Serviceclass(
    		UpiMerchantRegRepository upiMerchantRegRepository,
    		UserMasterRepository userMasterRepository,
    		UpiTransactionRepository upiTransactionRepository,
    		RestTemplate restTemplate) {
    	
        this.upiMerchantRegRepository = upiMerchantRegRepository;
        this.userMasterRepository = userMasterRepository;
        this.upiTransactionRepository = upiTransactionRepository;
        this.restTemplate = restTemplate;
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
                request.getMobileNo(),
                null,
                0,
                timestamp
            );
        }
        UserMasterEntity user = optionalUser.get();
        
    	// Step 2: Check if merchant already registered
        boolean exists = upiMerchantRegRepository.existsByMobilenumber(user);
        if (exists) {
           
        	
        	return new UpiMerchantVerifyRegResponse(
                    "User already registered",
                    null,
                    null,
                    user.getUserName(),
                    user.getMobileNo(),
                    user.getUserid(),
                    0,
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
        merchant.setBankMerchantId("BANK" + request.getMobileNo());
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
                merchant.getStoreId(),
                merchant.getUserName(),
                user.getMobileNo(),          // from UserMasterEntity
                user.getUserid(),
                1,
                LocalDateTime.now()
                
        );
        
    }
  
 // Fetch all registered merchants
  
    public List<GetAllRegisteredMerchantsResponse> getAllRegisteredMerchants() {
        List<UpiMerchantRegEntity> merchantEntities = upiMerchantRegRepository.findAll();

        return merchantEntities.stream().map(merchant -> {
            GetAllRegisteredMerchantsResponse response = new GetAllRegisteredMerchantsResponse();
            response.setId(merchant.getId());
            response.setUserName(merchant.getUserName());
            response.setStoreId(merchant.getStoreId());
            response.setTerminalId(merchant.getTerminalId());
            response.setStatus(merchant.getStatus());
            response.setMobileNumber(merchant.getMobilenumber().getMobileNo());
            response.setUserId(merchant.getMobilenumber().getUserid());
            return response;
        }).collect(Collectors.toList());
    }
  
    
    /////////////////////////GENERATE STATIC QR CODE SERVICE CLASS CODE/////////////////
    
    private final String saltKey = "your_salt_key"; // From third-party provider
    private final String saltIndex = "1"; // example
    private final String qrUrl = "https://mercury-uat.pe.com/enterprise-sandbox/v1/sqr";
    //private final String qrUrl = "https://mercury-uat.phonepe.com/enterprise-sandbox/v1/sqr";
 
    
    public UpiStaticQRResponse createStaticQr(UpiStaticQRRequest request) throws JsonProcessingException {
    
    	// 1. Find Merchant by Mobile Number
    UpiMerchantRegEntity merchant = upiMerchantRegRepository.findByMobileNo(request.getMobileNumber())
            .orElseThrow(() -> new RuntimeException("Merchant not found"));

    // Step 2: Prepare JSON payload
    Map<String, Object> payloadMap = Map.of(
            "merchantId", request.getMerchantId(),
            "storeId", request.getStoreId(),
            "orderId", request.getOrderId(),
            "message", request.getMessage(),
            "amountRestrictionType", request.getAmountRestrictionType(),
            "activeTill", request.getActiveTill(),
            "mobilenumber", request.getMobileNumber()
    );
    
    String payloadJson = new ObjectMapper().writeValueAsString(payloadMap);
    String base64Payload = Base64.getEncoder().encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));

    // Step 3: Generate X-VERIFY
    String verifyString = base64Payload + "/v1/sqr" + saltKey;
    String sha256Hash = DigestUtils.sha256Hex(verifyString);
    String xVerifyHeader = sha256Hash + "###" + saltIndex;
    
    
    //STEP 4: Prepare Headers and Make API Call
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("X-VERIFY", xVerifyHeader);

    Map<String, String> requestBody = Map.of("request", base64Payload);
    HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

    ResponseEntity<UpiStaticQRResponse> response = restTemplate.exchange(
            qrUrl,
            HttpMethod.POST,
            entity,
            UpiStaticQRResponse.class
    );

    UpiStaticQRResponse responseBody = response.getBody();
    if (responseBody == null || !responseBody.isSuccess()) {
        throw new RuntimeException("QR API failed or returned invalid response");
    }
    
    
    //UpiStaticQRResponse.StaticQrData data = response.getBody().getData();

 // 5. Save Transaction
    UpiStaticQRResponse.StaticQrData data = responseBody.getData();
    
    // Step 6: Save to DB
    UpiTransactionEntity txn = new UpiTransactionEntity();
    txn.setMerchantId(request.getMerchantId()); 
    txn.setTranxId(data.getStaticQrCodeId());
    txn.setMerchentOrderId(request.getOrderId());
    txn.setMessage(request.getMessage());
    txn.setQrType("STATIC");
    txn.setStoreId(data.getStoreId());
    txn.setTerminalId(data.getTerminalId());
    txn.setSqrIntend(data.getIntent());
    txn.setStaticQr(data.getStaticQrCodeId());
    txn.setAmountRestrictionType(data.getAmountRestrictionType());
    txn.setCreatedAt(LocalDateTime.now());
    txn.setUpdatedAt(LocalDateTime.now());
    txn.setStatus("ENABLED");
    txn.setMerchant(merchant);

    upiTransactionRepository.save(txn);

    //return response.getBody();
    return responseBody;

    
    
}
    
    
    
 //////////////////////////////////ENABLE & DISABLE STATIC QR API SERVICE CODE///////////////////////////
   
    private final String baseQrUrl = "https://mercury-uat.pe.com/enterprise-sandbox/v1/sqr";

    public UpiStaticQrActionResponse updateStaticQrStatus(String merchantId, String qrCodeId, boolean enable) {
        String action = enable ? "enable" : "disable";
        String url = String.format("%s/%s/%s/%s", baseQrUrl, merchantId, qrCodeId, action);
        String verifyPath = String.format("/v1/sqr/%s/%s/%s", merchantId, qrCodeId, action);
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
        upiTransactionRepository.findByTranxIdAndMerchant_BankMerchantId(qrCodeId, merchantId)
                .ifPresent(txn -> {
                    txn.setStatus(enable ? "ENABLED" : "DISABLED");
                    txn.setUpdatedAt(LocalDateTime.now());
                    upiTransactionRepository.save(txn);
                });

        return body;
    }
    
    
    
    ///////////////////////////////////DISPLAY STATIC QR API SERVICE CLASS CODE//////////////////////////
    
    
   

    public DisplayStaticQRResponse getStaticQrDetails(DisplayStaticQRRequest request) {
        Optional<UpiTransactionEntity> optionalTxn = upiTransactionRepository
            .findTopByMobilenumberAndMerchantIdOrderByCreatedAtDesc(request.getMobileNumber(), request.getMerchantId());

        if (optionalTxn.isPresent()) {
            UpiTransactionEntity txn = optionalTxn.get();

            return new DisplayStaticQRResponse(
                txn.getTranxId(),
                txn.getMerchantId(),
                txn.getMobilenumber(),
                txn.getStaticQr(),
                txn.getQrType(),
                txn.getMessage(),
                txn.getStoreId(),
                txn.getTerminalId(),
                txn.getSqrIntend(),
                txn.getAmountRestrictionType(),
                txn.getStatus(),
                txn.getCreatedAt(),
                1, // ✅ status = found
                LocalDateTime.now() // ✅ current timestamp
            );
        } else {
            // return empty response with status = 0
            return new DisplayStaticQRResponse(
                null,
                request.getMerchantId(),
                request.getMobileNumber(),
                null,
                null,
                "Static QR not found for given merchant",
                null,
                null,
                null,
                null,
                null,
                null,
                0, // ✅ status = not found
                LocalDateTime.now()
            );
        }
    }

   
    //////////////////////////////////CHECK STATIC QR TRANSACTION API SERVICE CODE////////////////////////
    
    
    //private final String saltKey = "your_salt_key";
    //private final String saltIndex = "1";

    private final String baseUrl = "https://mercury-uat.pe.com/enterprise-sandbox";

    public UpiStatusCheckResponse checkStatus(String merchantId, String transactionId) {
        String path = "/v3/transaction/" + merchantId + "/" + transactionId + "/status";
        String xVerify = generateXVerify(path);
    
    
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("X-VERIFY", xVerify);
        headers.set("X-PROVIDER-ID", "your-provider-id");

        HttpEntity<String> entity = new HttpEntity<>(headers);
        String url = baseUrl + path;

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
        	
        	//UpiStatusCheckResponse outer = new UpiStatusCheckResponse();
        	//UpiStatusCheckResponse.StatusData failedData = outer.new StatusData();  // Required for non-static inner classes


            failedData.setMerchantId(merchantId);
            failedData.setTransactionId(transactionId);
            failedData.setProviderReferenceId(dataNode != null && dataNode.has("providerReferenceId") ? dataNode.get("providerReferenceId").asText() : null);
            failedData.setAmount(dataNode != null && dataNode.has("amount") ? new BigDecimal(dataNode.get("amount").asLong()).divide(BigDecimal.valueOf(100)) : null);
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
        upiTransactionRepository.findByTranxIdAndMerchant_BankMerchantId(transactionId, merchantId)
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

        UpiStatusCheckResponse.StatusData statusData = new UpiStatusCheckResponse.StatusData(
                dataNode.get("transactionId").asText(),
                dataNode.get("merchantId").asText(),
                dataNode.get("providerReferenceId").asText(),
                new BigDecimal(dataNode.get("amount").asLong()).divide(BigDecimal.valueOf(100)),
                payStatus,
                dataNode.get("payResponseCode").asText(),
                null,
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
    
    public UpiCallbackDecodedData handleCallback(String base64Response, String xVerifyHeader) throws Exception {
        // Signature validation
        if (!SignatureUtil.isValidSignature(base64Response, xVerifyHeader)) {
            throw new RuntimeException("Invalid Signature");
        }

        // Decode and map
        String decodedJson = Base64Util.decode(base64Response);
        ObjectMapper mapper = new ObjectMapper();
        UpiCallbackDecodedData callbackData = mapper.readValue(decodedJson, UpiCallbackDecodedData.class);

        // Update transaction
        String tranxId = callbackData.getData().getTransactionId();
        UpiTransactionEntity txn = upiTransactionRepository.findByTranxId(tranxId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        txn.setStatus(callbackData.getData().getPaymentState());
        txn.setUpdatedAt(LocalDateTime.now());
        txn.setUtr(callbackData.getData().getPaymentModes().get(0).getUtr());

        upiTransactionRepository.save(txn);

        return callbackData;
    }
    
   /* public UpiCallbackDecodedData handleCallback(UpiCallbackDecodedData callbackData, String xVerifyHeader) {
        // Optional: Verify signature on pre-decoded body if needed — or skip
        String tranxId = callbackData.getData().getTransactionId();
        UpiTransactionEntity txn = upiTransactionRepository.findByTranxId(tranxId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        txn.setStatus(callbackData.getData().getPaymentState());
        txn.setUpdatedAt(LocalDateTime.now());
        txn.setUtr(callbackData.getData().getPaymentModes().get(0).getUtr());

        upiTransactionRepository.save(txn);

        return callbackData;
    }
*/
    
    
    
    

}