package com.example.PNB.APIs.pnbController;

import java.util.Collections;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.PNB.APIs.dto.DecodedCallbackResponse;
import com.example.PNB.APIs.dto.DisplayDynamicQrRequest;
import com.example.PNB.APIs.dto.DisplayDynamicQrResponse;
import com.example.PNB.APIs.dto.DisplayStaticQRRequest;
import com.example.PNB.APIs.dto.DisplayStaticQRResponse;
import com.example.PNB.APIs.dto.DynamicPaymentStatusResponse;
import com.example.PNB.APIs.dto.GetAllRegisteredMerchantsResponse;
import com.example.PNB.APIs.dto.UpiCallbackDecodedData;
import com.example.PNB.APIs.dto.UpiCallbackRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegRequest;
import com.example.PNB.APIs.dto.UpiMerchantVerifyRegResponse;
import com.example.PNB.APIs.dto.UpiStaticQRRequest;
import com.example.PNB.APIs.dto.UpiStaticQRResponse;
import com.example.PNB.APIs.dto.UpiStaticQrActionResponse;
import com.example.PNB.APIs.dto.UpiStatusCheckResponse;
import com.example.PNB.APIs.exceptions.MerchantNotFoundException;
import com.example.PNB.APIs.pnbServices.Upi_Serviceclass;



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
	public ResponseEntity<Page<GetAllRegisteredMerchantsResponse>> getAllRegisteredMerchants(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {

	    Page<GetAllRegisteredMerchantsResponse> merchants = upi_Serviceclass.getAllRegisteredMerchants(page, size);
	    return ResponseEntity.ok(merchants);
	}
	
    
    
    ////////////////////GENERATE STATIC QR API.s Controller/////////////// 
   
    @PostMapping("/create-static-qr")
    public ResponseEntity<UpiStaticQRResponse> generateStaticQr(@RequestBody UpiStaticQRRequest request) {
        try {
            UpiStaticQRResponse response =  upi_Serviceclass.createStaticQr(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new UpiStaticQRResponse(false, e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new UpiStaticQRResponse(false, "Internal server error", null));
        }
    }
	
	
    //////////////////////////////ENABLE SQR API.s CONTROLLER CODE/////////////////////////
    
    @PutMapping("/{merchantId}/{staticQrCodeId}/enable")
    public ResponseEntity<UpiStaticQrActionResponse> enableQr(
            @PathVariable String merchantId,
            @PathVariable String staticQrCodeId) {
    	UpiStaticQrActionResponse response = upi_Serviceclass.updateStaticQrStatus(merchantId, staticQrCodeId, true);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{merchantId}/{staticQrCodeId}/disable")
    public ResponseEntity<UpiStaticQrActionResponse> disableQr(
            @PathVariable String merchantId,
            @PathVariable String staticQrCodeId) {
    	UpiStaticQrActionResponse response = upi_Serviceclass.updateStaticQrStatus(merchantId, staticQrCodeId, false);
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
            //@PathVariable String tranxId) {
            @PathVariable("transactionId") String tranxId) {

        UpiStatusCheckResponse response = upi_Serviceclass.checkStatus(merchantId, tranxId);
        return ResponseEntity.ok(response);
    }
    
    
    
   
   ////////////////////////////////////CALL BACK API.s FOR STATIC QR////////////////////
   
    @PostMapping("/Call-back-staticqr")
    public ResponseEntity<UpiCallbackDecodedData> handleStaticQrCallback(
            @RequestBody UpiCallbackRequest callbackRequest,
            @RequestHeader("x-verify") String xVerifyHeader) {

        UpiCallbackDecodedData response = upi_Serviceclass.handleStaticQrCallback(callbackRequest.getResponse(), xVerifyHeader);

        if (!response.isSuccess()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.ok(response);
    }


    //////////////////////////////CHECK DYNAMIC QR TRANSACTION STATUS API.s////////////////
    
    @GetMapping("/check-dynamic-status/{merchantId}/{tranxId}")
    public ResponseEntity<?> checkDynamicStatus(
            @PathVariable String merchantId,
            @PathVariable String tranxId) {
        try {
            DynamicPaymentStatusResponse response = upi_Serviceclass.checkDynamicQrStatus(merchantId, tranxId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }
    
    
    
    
    ////////////////////////////////DYNAMIC QR CALL BACK API.s////////////////////////
   
    @PostMapping("/Dqr-callback")
    public ResponseEntity<DecodedCallbackResponse> handlePhonePeCallback(
            @RequestHeader("x-verify") String xVerify,
            @RequestBody Map<String, String> payload
    ) {
        String encodedResponse = payload.get("response");
        DecodedCallbackResponse result = upi_Serviceclass.handleCallback1(encodedResponse, xVerify);
        return ResponseEntity.ok(result);
    }


//////////////////////////////////////DISPLAY DYNAMIC QR CODE API CONTROLLER CLASS API.s////////////////////////////
    
    @PostMapping("/display-dynamicQR")
    public ResponseEntity<DisplayDynamicQrResponse> createDynamicQR(
            @Valid @RequestBody DisplayDynamicQrRequest request) {
        try {
            DisplayDynamicQrResponse response = upi_Serviceclass.createDynamicQR(request);

            // Return 200 if success, 400 if failure
            HttpStatus status = response.isSuccess() ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
            return new ResponseEntity<>(response, status);

        } catch (IllegalArgumentException e) {
            // Handle missing fields
            DisplayDynamicQrResponse errorResponse = new DisplayDynamicQrResponse();
            errorResponse.setSuccess(false);
            errorResponse.setCode("VALIDATION_ERROR");
            errorResponse.setMessage(e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);

        } catch (MerchantNotFoundException e) {
            // Handle merchant not found
            DisplayDynamicQrResponse errorResponse = new DisplayDynamicQrResponse();
            errorResponse.setSuccess(false);
            errorResponse.setCode("MERCHANT_NOT_FOUND");
            errorResponse.setMessage(e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            // Handle unexpected errors
            DisplayDynamicQrResponse errorResponse = new DisplayDynamicQrResponse();
            errorResponse.setSuccess(false);
            errorResponse.setCode("INTERNAL_SERVER_ERROR");
            errorResponse.setMessage("Unexpected error occurred: " + e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
   
	
}


