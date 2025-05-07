package com.example.PNB.APIs.pnbController;

import java.util.Base64;
import java.util.List;

import org.apache.logging.log4j.LogManager;



import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.PNB.APIs.dto.DisplayStaticQRRequest;
import com.example.PNB.APIs.dto.DisplayStaticQRResponse;
import com.example.PNB.APIs.dto.GetAllRegisteredMerchantsResponse;
import com.example.PNB.APIs.dto.UpiCallbackDecodedData;
import com.example.PNB.APIs.dto.UpiCallbackRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegResponse;
import com.example.PNB.APIs.dto.UpiStaticQRRequest;
import com.example.PNB.APIs.dto.UpiStaticQRResponse;
import com.example.PNB.APIs.dto.UpiStaticQrActionResponse;
import com.example.PNB.APIs.dto.UpiStatusCheckResponse;
import com.example.PNB.APIs.pnbServices.Upi_Serviceclass;
import com.fasterxml.jackson.databind.ObjectMapper;



@RestController
@RequestMapping("/upi")
//@AllArgsConstructor
public class UPI_Controller {

   
	private static final Logger logger = LogManager.getLogger(UPI_Controller.class);

    
    
    
private final Upi_Serviceclass upi_Serviceclass;
	
	@Autowired
	 public UPI_Controller(Upi_Serviceclass upi_Serviceclass) {
		
		this.upi_Serviceclass = upi_Serviceclass;
	}
    
    
	/////////////////////////////////////////////Verify Merchent Mobile Number is exist or NOT///////////////
	
	//////////////////Registration API.s//////////////
	
	@PostMapping("/register-merchent-upi")
    public ResponseEntity<UpiMerchantVerifyRegResponse> registerMerchant(@RequestBody UpiMerchantVerifyRegRequest request) {
        UpiMerchantVerifyRegResponse response = upi_Serviceclass.registerMerchant(request);
        return ResponseEntity.ok(response);
    }
	
	// Fetch all registered merchants
    @GetMapping("/all-registered-merchent")
    public ResponseEntity<List<GetAllRegisteredMerchantsResponse>> getAllRegisteredMerchants() {
        List<GetAllRegisteredMerchantsResponse> merchants = upi_Serviceclass.getAllRegisteredMerchants();
        return ResponseEntity.ok(merchants);
    }
	
    
    
    ////////////////////GENERATE STATIC QR API.s Controller///////////////
    
    
    @PostMapping("/create-static-qr")
    public ResponseEntity<UpiStaticQRResponse> generateStaticQr(@RequestBody UpiStaticQRRequest request) {
        try {
            UpiStaticQRResponse response = upi_Serviceclass.createStaticQr(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new UpiStaticQRResponse(false, null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new UpiStaticQRResponse(false, null));
        }
    }

  
    //////////////////////////////ENABLE SQR API.s CONTROLLER CODE/////////////////////////
    
    @PutMapping("/{merchantId}/{qrCodeId}/enable")
    public ResponseEntity<UpiStaticQrActionResponse> enableQr(
            @PathVariable String merchantId,
            @PathVariable String qrCodeId) {
    	UpiStaticQrActionResponse response = upi_Serviceclass.updateStaticQrStatus(merchantId, qrCodeId, true);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{merchantId}/{qrCodeId}/disable")
    public ResponseEntity<UpiStaticQrActionResponse> disableQr(
            @PathVariable String merchantId,
            @PathVariable String qrCodeId) {
    	UpiStaticQrActionResponse response = upi_Serviceclass.updateStaticQrStatus(merchantId, qrCodeId, false);
        return ResponseEntity.ok(response);
    }
    
    
    
    
    //////////////////////////////DISPLAY STATIC QR API.s CONTROLLER CLASS////////////////////////
    
    
    @PostMapping("/display-static-qr")
    public ResponseEntity<DisplayStaticQRResponse> displayStaticQr(@RequestBody DisplayStaticQRRequest request) {
        DisplayStaticQRResponse response = upi_Serviceclass.getStaticQrDetails(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    
   //////////////////////////////CHECK STATIC QR TRANSACTION STATUS API.s///////////////////
    
    
    @GetMapping("transaction/{merchantId}/{transactionId}/status")
    public ResponseEntity<UpiStatusCheckResponse> checkStatus(
            @PathVariable String merchantId,
            @PathVariable String transactionId) {

        UpiStatusCheckResponse response = upi_Serviceclass.checkStatus(merchantId, transactionId);
        return ResponseEntity.ok(response);
    }
    
    
    
   
   ////////////////////////////////////CALL BACK API.s FOR STATIC QR////////////////////
    
    @PostMapping("/Call-back-staticqr")
    public ResponseEntity<UpiCallbackDecodedData> handleStaticQrCallback(
            @RequestBody UpiCallbackRequest request,
            @RequestHeader("timestamp") String timestamp
    ) {
        try {
            // Step 1: Decode Base64
            byte[] decodedBytes = Base64.getDecoder().decode(request.getResponse());
            String decodedJson = new String(decodedBytes);

            // Step 2: Parse JSON into Java object
            ObjectMapper objectMapper = new ObjectMapper();
            UpiCallbackDecodedData data = objectMapper.readValue(decodedJson, UpiCallbackDecodedData.class);

            // Step 3: Proceed with business logic
            return ResponseEntity.ok(data);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    
   

	
	
	
    }
    
	
}


