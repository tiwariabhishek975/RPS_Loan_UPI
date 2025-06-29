package com.Leadservices.API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.Leadservices.API.entity.DynamicExcelData;
import com.Leadservices.API.services.ExcelImportService;
import com.Leadservices.API.services.OperatorMapper;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/json")
@CrossOrigin(origins = "*")
public class ExcelImportController {

    private final ExcelImportService jsonDataService;

    @Autowired
    public ExcelImportController(ExcelImportService jsonDataService) {
        this.jsonDataService = jsonDataService;
    }

    @PostMapping(value = "/upload", consumes = "multipart/form-data")
    public ResponseEntity<?> uploadJsonFile(
            @RequestPart("file") MultipartFile file,
            @RequestParam("operator") String operator) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("File is empty");
            }
            if (operator == null || operator.isEmpty()) {
                return ResponseEntity.badRequest().body("Operator name is required");
            }
            
            // Map operator alias to standard name
            String mappedOperator = OperatorMapper.mapOperator(operator);
            DynamicExcelData savedEntity = jsonDataService.saveJsonFile(file, mappedOperator);
            return ResponseEntity.ok(savedEntity);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("File processing error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Server error: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<DynamicExcelData>> getAllJsonData() {
        return ResponseEntity.ok(jsonDataService.getAllJsonData());
    }

    @GetMapping("/operator/{operatorName}")
    public ResponseEntity<List<DynamicExcelData>> getJsonDataByOperator(
            @PathVariable String operatorName) {
        // Use the service method that handles operator mapping internally
        List<DynamicExcelData> data = jsonDataService.getJsonDataByOperatorWithMapping(operatorName);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/filter")
    public ResponseEntity<?> getFilteredData(
            @RequestParam String operator,
            @RequestParam String circle,
            @RequestParam(name = "search-amount", required = false) String searchAmount) {
        
        // Validate search-amount parameter
        Double amount = null;
        if (searchAmount != null && !searchAmount.isEmpty()) {
            try {
                amount = Double.parseDouble(searchAmount);
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest()
                    .body("Invalid search-amount: Must be a valid number");
            }
        }
        
        // Pass the original operator parameter to service - let service handle mapping
        List<DynamicExcelData> data = 
            jsonDataService.getFilteredData(operator, circle, amount);
        return ResponseEntity.ok(data);
    }
}