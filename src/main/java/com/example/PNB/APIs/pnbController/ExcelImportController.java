package com.example.PNB.APIs.pnbController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.PNB.APIs.pnbServices.ExcelImportService;
import com.example.PNB.APIs.PNBEntity.DynamicExcelData;

import java.util.HashMap;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.LinkedHashMap;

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


    // Modified to support BOTH query parameter and path variable
    @GetMapping(value = {"/data", "/data/{operator}"})
    public ResponseEntity<?> getAllExcelData(
        @PathVariable(required = false) String operator,
        @RequestParam(required = false) String operatorParam
    ) {
        try {
            // Resolve operator from path variable or query parameter
            String finalOperator = (operator != null) ? operator : operatorParam;
            
            List<DynamicExcelData> allData;

            if (finalOperator != null && !finalOperator.isEmpty()) {
                allData = importService.getDataByOperator(finalOperator);
            } else {
                allData = importService.getAllData();
            }

            // Debug logs
            System.out.println("Final operator used: " + finalOperator);
            System.out.println("Records found: " + allData.size());

            if (allData.isEmpty()) {
                return ResponseEntity.ok(Map.of(
                    "status", "info",
                    "message", finalOperator != null ? 
                        "No data found for operator: " + finalOperator : 
                        "No data found in the database"
                ));
            }

            // Process headers and data
            Set<String> allHeaders = new LinkedHashSet<>();
            List<Map<String, Object>> records = new ArrayList<>();
            for (DynamicExcelData data : allData) {
                if (data.getDataJson() != null) {
                    allHeaders.addAll(data.getDataJson().keySet());
                    records.add(data.getDataJson());
                }
            }

            Map<String, Object> response = new LinkedHashMap<>();
            if (finalOperator != null) {
                response.put("operator", finalOperator);
            }
            response.put("headers", new ArrayList<>(allHeaders));
            response.put("data", records);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.err.println("Error in getAllExcelData: " + e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "status", "error",
                "message", "Failed to fetch data: " + e.getMessage()
            ));
        }
    }
 // Existing endpoint (kept for backward compatibility)
    @GetMapping("/data/operator/{operator}")
    public ResponseEntity<?> getDataByOperatorLegacy(@PathVariable String operator) {
        return getAllExcelData(operator, null);
    }
}