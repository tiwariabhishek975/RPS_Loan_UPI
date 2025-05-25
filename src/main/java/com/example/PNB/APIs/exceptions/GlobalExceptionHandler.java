package com.example.PNB.APIs.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.example.PNB.APIs.dto.DisplayDynamicQrResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

    // Handle custom exceptions
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> handleUserNotFoundException(
    		UserNotFoundException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value()); // 200 status in response body
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.OK); // 200 status in response entity
    }
    
    
    @ExceptionHandler(MerchantAlreadyRegisteredException.class)
    public ResponseEntity<Object> handleMerchantAlreadyRegisteredException(
    		MerchantAlreadyRegisteredException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value()); // 200 status in response body
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.OK); // 200 status in response entity
    }
    
    
    
    
 // Handle custom exceptions
    @ExceptionHandler(MobileNumberAlreadyExistsException.class)
    public ResponseEntity<Object> handleMobileNumberAlreadyExistsException(
            MobileNumberAlreadyExistsException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value()); // 200 status in response body
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.OK); // 200 status in response entity
    }
    
    
    
 // Handle custom exceptions
    @ExceptionHandler(TransactionNotFoundException.class)
    public ResponseEntity<Object> handleTransactionNotFoundException(
            TransactionNotFoundException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NOT_FOUND.value()); // 404 in body
        response.put("error", "Transaction Not Found");
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND); // 404 in header
    }

    @ExceptionHandler(TransactionAlreadyExistsException.class)
    public ResponseEntity<Object> handleTransactionAlreadyExistsException(
            TransactionAlreadyExistsException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value()); // 200 status in response body
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.OK); // 200 in response
    }
    
    @ExceptionHandler(MerchantNotFoundException.class)
    public ResponseEntity<Object> handleMerchantNotFoundException(
    		MerchantNotFoundException ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.OK.value()); // 200 status in response body
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.OK); // 200 status in response entity
    }
    
    @ExceptionHandler(QrNotFoundException.class)
    public ResponseEntity<DisplayDynamicQrResponse> handleQrNotFound(QrNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new DisplayDynamicQrResponse(false, "NOT_FOUND", ex.getMessage(), null));
    }

    // Handle generic exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGenericException(Exception ex, WebRequest request) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("message", ex.getMessage());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        StringBuilder sb = new StringBuilder("Invalid request data: ");
        ex.getBindingResult().getAllErrors().forEach(error -> sb.append(error.getDefaultMessage()).append(" "));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(sb.toString());
    }

    
    
}
