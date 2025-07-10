package com.Leadservices.API.services;

import java.nio.charset.StandardCharsets;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.ArrayList;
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
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.web.client.RestTemplate;

import com.Leadservices.API.dto.DecodedCallbackResponse;
import com.Leadservices.API.dto.DisplayDynamicQrRequest;
import com.Leadservices.API.dto.DisplayDynamicQrResponse;
import com.Leadservices.API.dto.DisplayStaticQRRequest;
import com.Leadservices.API.dto.DisplayStaticQRResponse;
import com.Leadservices.API.dto.DynamicPaymentStatusResponse;
import com.Leadservices.API.dto.GetAllRegisteredMerchantsResponse;
import com.Leadservices.API.dto.RegisterMerchantWithBankRequest;
import com.Leadservices.API.dto.RegisterMerchantWithBankResponse;
import com.Leadservices.API.dto.UpiCallbackDecodedData;
import com.Leadservices.API.dto.UpiMerchantVerifyRegRequest;
import com.Leadservices.API.dto.UpiMerchantVerifyRegResponse;
import com.Leadservices.API.dto.UpiReportRequest;
import com.Leadservices.API.dto.UpiReportResponse;
import com.Leadservices.API.dto.UpiStaticQRRequest;
import com.Leadservices.API.dto.UpiStaticQRResponse;
import com.Leadservices.API.dto.UpiStaticQrActionResponse;
import com.Leadservices.API.dto.UpiStatusCheckResponse;
import com.Leadservices.API.dto.DecodedCallbackResponse.CallbackData;
import com.Leadservices.API.dto.DecodedCallbackResponse.PaymentMode;
import com.Leadservices.API.dto.UpiStaticQRResponse.StaticQrData;
import com.Leadservices.API.entity.UpiMerchantRegEntity;
import com.Leadservices.API.entity.UpiTransactionEntity;
import com.Leadservices.API.entity.UserMasterEntity;
import com.Leadservices.API.exceptions.MerchantNotFoundException;
import com.Leadservices.API.repository.UpiMerchantRegRepository;
import com.Leadservices.API.repository.UpiTransactionRepository;
import com.Leadservices.API.repository.UserMasterRepository;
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

    ////////////////////////////////// Mobile no verify service class for Merchant
    ////////////////////////////////// Registration///////////////////////

    public UpiMerchantVerifyRegResponse registerMerchant(UpiMerchantVerifyRegRequest request) {

        LocalDateTime timestamp = LocalDateTime.now();

        // Step 1: Check if mobile exists in user_master
        Optional<UserMasterEntity> optionalUser = userMasterRepository.findByMobileNo(request.getMobileNo());

        if (!optionalUser.isPresent()) {
            // Return response if user not found
            return new UpiMerchantVerifyRegResponse(
                    "User not found",
                    null,
                    null,
                    null,
                    null,
                    request.getMobileNo(),
                    null,
                    "Not Found",
                    timestamp);
        }
        UserMasterEntity user = optionalUser.get();

        // Step 2: Check if merchant already registered
        Optional<UpiMerchantRegEntity> existingMerchantOpt = upiMerchantRegRepository.findByMobilenumber(user);

        if (existingMerchantOpt.isPresent()) {
            UpiMerchantRegEntity existingMerchant = existingMerchantOpt.get();

            return new UpiMerchantVerifyRegResponse(
                    "User already Created",
                    existingMerchant.getMerchantId(),
                    existingMerchant.getTerminalId(),
                    existingMerchant.getStoreId(),
                    user.getUserName(),
                    user.getMobileNo(),
                    user.getUserid(),
                    "Already Created",
                    timestamp);
        }

        UpiMerchantRegEntity merchant = new UpiMerchantRegEntity();

        merchant.setMobilenumber(user);
        merchant.setUserid(user.getUserid());

        merchant.setEmailId(user.getEmailId());
        merchant.setUserName(user.getUserName());
        // merchant.setMerchantFirstName("Merchant"); // You can set proper name if
        // available
        // merchant.setMerchantLastName("Name");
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
        merchant.setStatus("Created"); // <-- Dynamic String status

        merchant.setAccountType(user.getAccountType());
        merchant.setAccountNo(user.getAccountNo());
        merchant.setIfscCode(user.getIfscCode());

        upiMerchantRegRepository.save(merchant);

        // return new UpiMerchantVerifyRegResponse("Merchant registered successfully",
        // user, merchant); //////////Getting all Response

        return new UpiMerchantVerifyRegResponse(
                "Merchant Created successfully",

                merchant.getTerminalId(),
                merchant.getMerchantId(),
                merchant.getStoreId(),
                merchant.getUserName(),
                user.getMobileNo(), // from UserMasterEntity
                user.getUserid(),
                "Created",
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

    
    ////////////////////////////RegisterMerchantWithBank///////////////////////
    
    
    
    @Transactional
    public RegisterMerchantWithBankResponse registerMerchantWithBank(RegisterMerchantWithBankRequest request) {
        LocalDateTime now = LocalDateTime.now();

        // 🟡 Step 0: Logging request
        System.out.println("=== Starting registerMerchantWithBank ===");
        System.out.println("Request object: " + request);

        Optional<UserMasterEntity> optionalUser = userMasterRepository.findByMobileNo(request.getMobileNo());
        if (!optionalUser.isPresent()) {
            System.out.println("User not found for mobile number: " + request.getMobileNo());

            return new RegisterMerchantWithBankResponse(
                    "User not found",
                    request.getMobileNo(),
                    null, null, null,
                    "FAILED",
                    now
            );
        }

        UserMasterEntity user = optionalUser.get();

        Optional<UpiMerchantRegEntity> existingMerchantOpt = upiMerchantRegRepository.findByMobilenumber(user);
        if (existingMerchantOpt.isPresent()) {
            UpiMerchantRegEntity existingMerchant = existingMerchantOpt.get();

            boolean isMatch = request.getMerchantId().equals(existingMerchant.getMerchantId()) &&
                              request.getStoreId().equals(existingMerchant.getStoreId()) &&
                              request.getTerminalId().equals(existingMerchant.getTerminalId());

            if (isMatch) {
                // 🟡 Log matching condition
                System.out.println("Merchant already exists with matching details. Updating status to REGISTERED.");

                existingMerchant.setStatus("REGISTERED");
                existingMerchant.setMerchentStatus("REGISTERED");
                existingMerchant.setUpdatedAt(now);
                upiMerchantRegRepository.save(existingMerchant);

                RegisterMerchantWithBankResponse response = new RegisterMerchantWithBankResponse(
                        "Merchant record matched and status updated to REGISTERED",
                        request.getMobileNo(),
                        existingMerchant.getMerchantId(),
                        existingMerchant.getTerminalId(),
                        existingMerchant.getStoreId(),
                        "REGISTERED",
                        now
                );

                // 🟡 Log response
                System.out.println("Response object: " + response);
                return response;
            }

            // 🟡 Log mismatch case
            System.out.println("Merchant already registered with different merchant/store/terminal details.");

            RegisterMerchantWithBankResponse response = new RegisterMerchantWithBankResponse(
                    "Merchant already registered with different details",
                    request.getMobileNo(),
                    existingMerchant.getMerchantId(),
                    existingMerchant.getTerminalId(),
                    existingMerchant.getStoreId(),
                    "EXISTS",
                    now
            );

            // 🟡 Log response
            System.out.println("Response object: " + response);
            return response;
        }

        // 🟡 Log new merchant creation
        System.out.println("No existing merchant found. Creating new merchant entry...");

        UpiMerchantRegEntity merchant = new UpiMerchantRegEntity();
        merchant.setMobilenumber(user);
        merchant.setUserid(user.getUserid());
        merchant.setEmailId(user.getEmailId());
        merchant.setUserName(user.getUserName());
        merchant.setMerchantFirstName(user.getUserName());
        merchant.setMerchantLastName("NA");
        merchant.setKycStatus("COMPLETED");

        merchant.setMerchantId(request.getMerchantId());
        merchant.setTerminalId(request.getTerminalId());
        merchant.setStoreId(request.getStoreId());

        merchant.setRegestrationDate(LocalDate.now());
        merchant.setMerchentStatus("REGISTERED");
        merchant.setStatus("REGISTERED");
        merchant.setUpiType("STATIC");
        merchant.setAmountRestrictionType("NONE");

        merchant.setAccountType(user.getAccountType());
        merchant.setAccountNo(user.getAccountNo());
        merchant.setIfscCode(user.getIfscCode());

        merchant.setTimestamp(now);
        merchant.setCreatedAt(now);
        merchant.setUpdatedAt(now);

        upiMerchantRegRepository.save(merchant);

        RegisterMerchantWithBankResponse response = new RegisterMerchantWithBankResponse(
                "Merchant registered successfully with bank",
                request.getMobileNo(),
                request.getMerchantId(),
                request.getTerminalId(),
                request.getStoreId(),
                "REGISTERED",
                now
        );

        // 🟡 Log response
        System.out.println("Response object: " + response);
        return response;
    }


    
    
    
    
    
    
    
    
    
    ///////////////////////// GENERATE STATIC QR CODE SERVICE CLASS
    ///////////////////////// CODE/////////////////

    @Value("${qr.saltKey}")
    private String saltKeystr;

    @Value("${qr.saltIndex}")
    private String saltIndex;

    @Value("${qr.qrUrl}")
    private String qrUrl;

    @Value("${dqr.init.dqrurl}")
    private String dqr_init_Url;

    @Value("${rps.callbackUrl}")
    private String callbackUrl;

    @Value("${sqr.baseurl}")
    private String baseSQRUrl;

    @Value("${pp.baseUrl}")
    private String baseUrl;

    @Value("${pp.providerid}")
    private String providerid;

    @Transactional
    public UpiStaticQRResponse createStaticQr(UpiStaticQRRequest request) throws JsonProcessingException {
        System.out.println("=== Starting generateStaticQr ===");
        System.out.println("Request object: " + request);

        // Step 1: Get merchant by mobile number
        UpiMerchantRegEntity merchant = upiMerchantRegRepository.findByMobileNo(request.getMobileNo())
                .orElseThrow(() -> new RuntimeException("Merchant not found for mobile: " + request.getMobileNo()));

                //System.out.println("Entered hereeeeeeeeeeeeeeeee " + merchant );
                System.out.println("Merchant fetched: " + merchant);

        // Step 2: Build payload
        Map<String, Object> payloadMap = new LinkedHashMap<>();
        String orderId = "ORD" + System.currentTimeMillis();
        payloadMap.put("merchantId", merchant.getMerchantId());
        payloadMap.put("storeId", merchant.getStoreId());
        payloadMap.put("orderId", orderId);
        payloadMap.put("amountRestrictionType", "NONE");
        payloadMap.put("activeTill", LocalDateTime.now().plusDays(30).toString());
        payloadMap.put("message", "Pay to " + merchant.getMerchantId());

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        String payloadJson = objectMapper.writeValueAsString(payloadMap);
        String base64Payload = Base64.getEncoder().encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));

        // Step 3: Create X-VERIFY header
        String verifyString = base64Payload + "/v1/sqr" + saltKeystr;
        String sha256Hash = DigestUtils.sha256Hex(verifyString);
        String xVerifyHeader = sha256Hash + "###" + saltIndex;

        // Step 4: Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerifyHeader);
        headers.set("X-MERCHANT-ID", merchant.getMerchantId());

        Map<String, String> body = new HashMap<>();
        body.put("request", base64Payload);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

        // Step 5: Call PhonePe API
        try {
            // Commented out actual API call for testing
            
            ResponseEntity<UpiStaticQRResponse> response = restTemplate.exchange(
                    qrUrl,
                    HttpMethod.POST,
                    entity,
                    UpiStaticQRResponse.class
            );

            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Failed to generate QR from PhonePe");
            }

            UpiStaticQRResponse responseBody = response.getBody();
            
            
            // Hardcoded response for testing
            // String testResponse = "{ \"success\": true, \"data\": { \"staticQrCodeId\": \"EQR2407291400248170583464\", \"merchantId\": \"TESTUAT\", \"storeId\": \"teststore1\", \"terminalId\": \"ET2407291400248170583056\", \"orderId\": \"testorder\", \"message\": \"test message for user\", \"amountRestrictionType\": \"UNKNOWN\", \"sourceType\": \"INTERNAL_API\", \"state\": \"ENABLED\", \"sqrIntend\": \"upi://pay?mode=02&pa=EQR2407291400248170583464@ybl&purpose=00&mc=5311&pn=PeMerchant&orgid=500044\", \"activeTill\": [ 2025, 1, 29, 13, 56, 9 ] } }";
            
            // ObjectMapper mapper = new ObjectMapper();
            // mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            // UpiStaticQRResponse responseBody = mapper.readValue(testResponse, UpiStaticQRResponse.class);
            
            // if (responseBody == null || responseBody.getData() == null) {
            //     throw new RuntimeException("Failed to parse test response");
            // }
            
             StaticQrData qrData = responseBody.getData();

          // Step 6: Update merchant
             merchant.setOrderId(orderId);
             merchant.setQrMessage("Pay to " + merchant.getMerchantId());
             merchant.setAmountRestrictionType("NONE");
             merchant.setStaticQrCodeId(qrData.getStaticQrCodeId());
             merchant.setSqrIntent(qrData.getSqrIntend());
             merchant.setSourceType(qrData.getSourceType());
             merchant.setState(qrData.getState());
             merchant.setMerchentStatus("QR_ACTIVE");

             // ✅ Set the final status to COMPLETED
             merchant.setStatus("COMPLETED");

             merchant.setUpiType("STATIC");
             merchant.setUpdatedAt(LocalDateTime.now());

             if (merchant.getCreatedAt() == null) {
                 merchant.setCreatedAt(LocalDateTime.now());
             }

             upiMerchantRegRepository.saveAndFlush(merchant);

            return responseBody;

        } catch (Exception e) {
        	System.out.println("Error in createStaticQr: " + e.getMessage());
            throw new RuntimeException("Failed to create static QR: " + e.getMessage());
        }
    }

    ////////////////////////////////// ENABLE & DISABLE STATIC QR API SERVICE
    ////////////////////////////////// CODE///////////////////////////


    public UpiStaticQrActionResponse updateStaticQrStatus(String merchantId, String staticQrCodeId, boolean enable) {
        String action = enable ? "enable" : "disable";
        String url = String.format("%s/%s/%s/%s", baseSQRUrl, merchantId, staticQrCodeId, action);
        String verifyPath = String.format("/v1/sqr/%s/%s/%s", merchantId, staticQrCodeId, action);
        String shaString = verifyPath + saltKeystr;
        String xVerify = DigestUtils.sha256Hex(shaString) + "###" + saltIndex;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerify);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<UpiStaticQrActionResponse> response = restTemplate.exchange(
                url,
                HttpMethod.PUT,
                entity,
                UpiStaticQrActionResponse.class);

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

    /////////////////////////////////// DISPLAY STATIC QR API SERVICE CLASS
    /////////////////////////////////// CODE//////////////////////////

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
                    LocalDateTime.now());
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
                    LocalDateTime.now());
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
                LocalDateTime.now());
    }

    ////////////////////////////////// CHECK STATIC QR TRANSACTION API SERVICE
    ////////////////////////////////// CODE////////////////////////

    public UpiStatusCheckResponse checkStatus(String merchantId, String tranxId) {
        String path = "/v3/transaction/" + merchantId + "/" + tranxId + "/status";
        String url = baseUrl + path;
        String xVerify = generateXVerify(path);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType( MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerify);
        headers.set("X-PROVIDER-ID", providerid);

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
            failedData.setProviderReferenceId(dataNode != null && dataNode.has("providerReferenceId")
                    ? dataNode.get("providerReferenceId").asText()
                    : null);
            failedData.setAmount(dataNode != null && dataNode.has("amount") ? dataNode.get("amount").asLong() : null);
            failedData.setPaymentState(
                    dataNode != null && dataNode.has("paymentState") ? dataNode.get("paymentState").asText() : null);
            failedData.setMerchantOrderId(
                    dataNode != null && dataNode.has("merchantOrderId") ? dataNode.get("merchantOrderId").asText()
                            : null);
            failedData.setPayResponseCode(
                    dataNode != null && dataNode.has("payResponseCode") ? dataNode.get("payResponseCode").asText()
                            : null);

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
                    ctxNode.has("terminalId") ? ctxNode.get("terminalId").asText() : null);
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
                ctx);

        return new UpiStatusCheckResponse(true, code, message, statusData);
    }

    private String generateXVerify(String path) {
        String raw = path + saltKeystr;
        String hash = DigestUtils.sha256Hex(raw);
        return hash + "###" + saltIndex;
    }

    public static String GenerateSha256FromBase64Json(String base64Encoded, String urlEndpoint) {
        String checksumString = base64Encoded + urlEndpoint;
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        // byte[] hash = md.digest(urlEndpoint.getBytes());
        md.update(checksumString.getBytes());
        byte[] byteData = md.digest();
        // Convert the byte array to a hexadecimal string
        StringBuilder checksum = new StringBuilder();
        for (byte b : byteData) {
            checksum.append(String.format("%02x", b));
        }
        return checksum.toString();
    }

    ////////////////////////////// CALL BACK API FOR STATIC QR SERVICE
    ////////////////////////////// CODE////////////////////////////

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

            if (callbackData.getData().getPaymentModes() != null
                    && !callbackData.getData().getPaymentModes().isEmpty()) {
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

    static String qrInitPath = "/v3/qr/init";

    @Transactional
    public DisplayDynamicQrResponse createDynamicQR(DisplayDynamicQrRequest req) throws Exception {
        // Validate user input
        if (req.getUserId() == null || req.getMobilenumber() == null || req.getAmount() == null) {
            throw new IllegalArgumentException("Missing required fields");
        }

        // Fetch merchant data
        UpiMerchantRegEntity merchant = upiMerchantRegRepository
                .findByUseridAndMobilenumber_MobileNo(req.getUserId(), req.getMobilenumber())
                .orElseThrow(() -> new MerchantNotFoundException("Merchant not found"));

        // String transactionId = "TX" + System.currentTimeMillis();

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("merchantId", merchant.getMerchantId());
        payload.put("transactionId", req.getTransactionId());
        payload.put("merchantOrderId", req.getTransactionId());
        payload.put("amount", req.getAmount());
        payload.put("storeId", merchant.getStoreId());
        payload.put("terminalId", merchant.getTerminalId());
        payload.put("expiresIn", (long) 1800);
        // payload.put("message", "Payment request");

        // Optional invoice details
        /*
         * if (req.getInvoiceNumber() != null) {
         * Map<String, String> invoiceDetails = new HashMap<>();
         * invoiceDetails.put("invoiceNumber", req.getInvoiceNumber());
         * invoiceDetails.put("invoiceDate", LocalDateTime.now().toString());
         * invoiceDetails.put("invoiceName", "invoice_" + req.getInvoiceNumber());
         * payload.put("invoiceDetails", invoiceDetails);
         * }
         */

        String transactionId = req.getTransactionId() != null ? req.getTransactionId()
                : req.getUserId() + "" + System.currentTimeMillis();

        // Convert to JSON + Base64
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        String jsonPayload = mapper.writeValueAsString(payload);

        logger.info("JSON Payload: {}", jsonPayload);

        System.out.println("JSON Payload: " + jsonPayload);
        String base64Payload = Base64.getEncoder().encodeToString(jsonPayload.getBytes(StandardCharsets.UTF_8));

        byte[] encodedBytes = Base64.getEncoder().encode(jsonPayload.getBytes());
        String base64EncodedString = new String(encodedBytes);

        // creating X-verify
        // String checksum = GenerateSha256FromBase64Json(base64EncodedString,
        // urlEndpoint);
        // checksum = checksum + "###1";
        // System.out.println("checksum: " + checksum);
        // String Val = generateXVerify(base64EncodedString + "/v3/qr/init");

        // System.out.println("Val: " + Val);

        // When creating the checksum:
        String verifyString = base64EncodedString + qrInitPath + saltKeystr;
        String checksum2 = DigestUtils.sha256Hex(verifyString) + "###" + saltIndex;
        System.out.println("checksum2: " + checksum2);

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", checksum2);
        headers.set("X-CALL-MODE", "POST");
        headers.set("X-CALLBACK-URL", callbackUrl);
        headers.set("X-PROVIDER-ID", providerid); // <-- Add this

        Map<String, String> wrapper = java.util.Collections.singletonMap("request", base64EncodedString);

        System.out.println("API_URL: " + dqr_init_Url);
        System.out.println("Headers: " + headers);
        System.out.println("Payload: " + wrapper);
        System.out.println("X-VERIFY raw string: " + verifyString);
        System.out.println("X-VERIFY hash: " + checksum2);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(wrapper, headers);

        String qrString = null;
        String providerRefId = null;
        String status = "PENDING";
        String errorMessage = null;

        try {
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> apiResponse = restTemplate.postForEntity(dqr_init_Url, entity, String.class);

            System.out.println("API Response Status Code: " + apiResponse.getBody());
            logger.info("API Response: {}", apiResponse.getBody());

            JsonNode node = mapper.readTree(apiResponse.getBody());
            if (node.path("success").asBoolean()) {
                status = "SUCCESS";
                qrString = node.path("data").path("qrString").asText();
                providerRefId = node.path("data").path("providerReferenceId").asText();
            } else {
                status = "FAILED";
                errorMessage = node.path("message").asText();
            }

        } catch (Exception e) {
            status = "FAILED";
            errorMessage = e.getMessage();
            e.printStackTrace();
            System.out.println("Error creating dynamic QR: " + e.getMessage());
        }

        // Save transaction
        UpiTransactionEntity txn = new UpiTransactionEntity();
        txn.setTranxId(transactionId);
        txn.setMerchentOrderId(transactionId);
        txn.setMerchant(merchant);
        txn.setMerchantId(merchant.getMerchantId());
        txn.setAmount(req.getAmount());
        txn.setQrType("DQR");
        txn.setTerminalId(merchant.getTerminalId());
        txn.setUserid(merchant.getUserid());
        txn.setStatus(status);
        txn.setDynamicQr(qrString != null ? qrString : "N/A");
        txn.setMobilenumber(merchant.getMobilenumber().getMobileNo());
        txn.setProviderReferenceId(providerRefId);
        txn.setCreatedAt(LocalDateTime.now());
        txn.setUpdatedAt(LocalDateTime.now());

        // if (req.getInvoiceNumber() != null) {
        // txn.setInvoiceNumber(req.getInvoiceNumber());
        // txn.setInvoiceDate(LocalDate.now());
        // txn.setInvoiceName("invoice_" + req.getInvoiceNumber());
        // }

        upiTransactionRepository.save(txn);

        // Build response
        DisplayDynamicQrResponse res = new DisplayDynamicQrResponse();
        res.setSuccess("SUCCESS".equals(status));
        res.setCode("SUCCESS".equals(status) ? "SUCCESS" : "FAILED");
        res.setMessage("SUCCESS".equals(status) ? "Your request has been successfully completed." : errorMessage);

        DisplayDynamicQrResponse.Data data = new DisplayDynamicQrResponse.Data();
        data.setMerchantId(merchant.getMerchantId());
        // data.setTranxId(transactionId);
        data.setAmount(req.getAmount());
        data.setQrString(qrString);

        res.setData(data);

        logger.info("Dynamic QR Response: {}", res);
        return res;
    }



    ////////////////////////////// Check Dynamic QR Payment Status Service
    ////////////////////////////// Code//////////////////////////

    public DynamicPaymentStatusResponse checkDynamicQrStatus(String merchantId, String tranxId) throws Exception {
        String path = "/v3/transaction/" + merchantId + "/" + tranxId + "/status";
        String url = baseUrl + path;
        String xVerify = generateXVerify(path);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-VERIFY", xVerify);
        headers.set("X-PROVIDER-ID", providerid);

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
        Optional<UpiTransactionEntity> optionalTxn = upiTransactionRepository.findByTranxIdAndMerchantId(tranxId,
                merchantId);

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
                body.path("message").asText("Status fetched"));
    }

    //////////////////////////////////// Dynamic QR Call Back API Service
    //////////////////////////////////// class///////////////////////////////////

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
            // txn.setQrCodeId(data.getTransactionContext().getQrCodeId());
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
    
    
    //////////////////////////////////UPI Report API Service class code///////////////////
    
    
    public UpiReportResponse generateReport(UpiReportRequest request) {
        LocalDate startDate = request.getReportDate();
        LocalDate endDate = request.getReportType().equalsIgnoreCase("DAILY")
                ? startDate
                : startDate.withDayOfMonth(startDate.lengthOfMonth());

        LocalDateTime startDateTime = startDate.atStartOfDay();
        LocalDateTime endDateTime = endDate.atTime(23, 59, 59);

        Long merchantCount = upiMerchantRegRepository.countByUserIdAndRegistrationDateRange(request.getUserId(), startDate, endDate);
        Long transactionCount = upiTransactionRepository.countTransactions(request.getUserId(), startDateTime, endDateTime);
        Long totalAmount = upiTransactionRepository.sumTransactionAmount(request.getUserId(), startDateTime, endDateTime);
        totalAmount = (totalAmount == null) ? 0 : totalAmount;

        List<Object[]> merchantData = upiTransactionRepository.findGroupedMerchantTransactions(request.getUserId(), startDateTime, endDateTime);

        List<UpiReportResponse.MerchantTransactionDetail> detailList = new ArrayList<>();
        for (Object[] obj : merchantData) {
            UpiReportResponse.MerchantTransactionDetail detail = new UpiReportResponse.MerchantTransactionDetail();
            detail.setMerchantId((String) obj[0]);
            detail.setStoreId((String) obj[1]);
            detail.setTotalTransactions((Long) obj[2]);
            detail.setTotalAmount((Long) obj[3]);
            detailList.add(detail);
        }

        UpiReportResponse response = new UpiReportResponse();
        response.setUserId(request.getUserId());
        response.setReportType(request.getReportType());
        response.setReportDate(request.getReportDate());
        response.setTotalMerchantsOnboarded(merchantCount);
        response.setTotalTransactions(transactionCount);
        response.setTotalTransactionAmount(totalAmount);
        response.setMerchantTransactionDetails(detailList);

        return response;
    }

}