package com.example.PNB.APIs.pnbController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.PNB.APIs.pnbServices.ExcelImportService;
import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/excel")
public class ExcelImportController {

    @Autowired
    private ExcelImportService importService;

    @PostMapping("/import")
    public ResponseEntity<?> importExcelData(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "batchSize", defaultValue = "500") int batchSize,
            @RequestParam(value = "operator", required = false) String operator) {

        try {
            long startTime = System.currentTimeMillis();
            int recordCount = importService.importJsonData(file, batchSize, operator);
            long endTime = System.currentTimeMillis();

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Data imported successfully");
            response.put("recordsImported", recordCount);
            if (operator != null && !operator.isEmpty()) {
                response.put("operator", operator);
            }
            response.put("timeElapsed", (endTime - startTime) + " ms");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", "Failed to import data: " + e.getMessage()
            ));
        }
    }

    @GetMapping(value = {"/data", "/data/{operator}"})
    public ResponseEntity<?> getAllExcelData(
        @PathVariable(required = false) String operator,
        @RequestParam(required = false) String operatorParam
    ) {
        try {
            String finalOperator = resolveOperator(operator, operatorParam);
            List<DynamicExcelData> allData = fetchData(finalOperator);
            double dataSizeMB = importService.getDataSizeMB(finalOperator);

            return buildResponse(finalOperator, allData, dataSizeMB);
        } catch (Exception e) {
            return handleError(e);
        }
    }

    // Helper methods
    private String resolveOperator(String pathOperator, String paramOperator) {
        String operator = pathOperator != null ? pathOperator : paramOperator;
        return operator != null ? operator.toLowerCase().trim() : null;
    }

    private List<DynamicExcelData> fetchData(String operator) {
        return operator != null ? 
            importService.getDataByOperator(operator) : 
            importService.getAllData();
    }

    private ResponseEntity<?> buildResponse(String operator, 
                                           List<DynamicExcelData> allData,
                                           double dataSizeMB) {
        if (allData.isEmpty()) {
            return createInfoResponse(operator);
        }
        return createSuccessResponse(operator, allData, dataSizeMB);
    }

    private ResponseEntity<?> createInfoResponse(String operator) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "info");
        response.put("message", operator != null ? 
            "No data found for operator: " + operator : 
            "No data found in the database");
        return ResponseEntity.ok(response);
    }

    private ResponseEntity<?> createSuccessResponse(String operator,
                                                   List<DynamicExcelData> allData,
                                                   double dataSizeMB) {
        Map<String, Object> response = new LinkedHashMap<>();
        if (operator != null) response.put("operator", operator);
        
        response.put("dataSizeMB", String.format("%.2f MB", dataSizeMB));
        response.put("headers", extractHeaders(allData));
        response.put("data", extractRecords(allData));
        
        return ResponseEntity.ok(response);
    }

    private List<String> extractHeaders(List<DynamicExcelData> allData) {
        return allData.stream()
            .flatMap(data -> data.getDataJson().keySet().stream())
            .distinct()
            .collect(Collectors.toList());
    }

    private List<Map<String, Object>> extractRecords(List<DynamicExcelData> allData) {
        return allData.stream()
            .map(DynamicExcelData::getDataJson)
            .collect(Collectors.toList());
    }

    private ResponseEntity<?> handleError(Exception e) {
        System.err.println("Error in getAllExcelData: " + e.getMessage());
        return ResponseEntity.badRequest().body(Map.of(
            "status", "error",
            "message", "Failed to fetch data: " + e.getMessage()
        ));
    }

    @GetMapping("/data/operator/{operator}")
    public ResponseEntity<?> getDataByOperatorLegacy(@PathVariable String operator) {
        return getAllExcelData(operator, null);
    }
}