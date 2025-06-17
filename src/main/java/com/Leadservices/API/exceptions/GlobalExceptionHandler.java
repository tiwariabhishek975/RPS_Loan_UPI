package com.Leadservices.API.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

import com.Leadservices.API.dto.DisplayDynamicQrResponse;
import com.Leadservices.API.exceptions.InsufficientBalanceException;
import com.Leadservices.API.exceptions.InvalidOTPException;
import com.Leadservices.API.exceptions.ResourceNotFoundException;
import com.Leadservices.API.exceptions.ValidationException;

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

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleValidationException(ValidationException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleInsufficientBalance(InsufficientBalanceException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidOTPException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<String> handleInvalidOTP(InvalidOTPException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
    
}
