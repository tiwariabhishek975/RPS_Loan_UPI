package com.example.PNB.APIs.pnbServices;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import com.example.PNB.APIs.PNBRepository.DynamicExcelRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ExcelImportService {

    @Autowired
    private DynamicExcelRepository repository;

    private final ObjectMapper objectMapper = new ObjectMapper();
    
    // we can expand this list as needed
    private static final Set<String> VALID_OPERATORS = new HashSet<>(
        Arrays.asList("jio", "airtel", "vodafone idea", "mtnl", "bsnl", "vi")
    );
//
    @Transactional
    public int importJsonData(MultipartFile file, int batchSize, String operator) throws IOException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Please upload a JSON file");
        }
        
        // Validate operator if provided
        if (operator != null && !operator.isEmpty()) {
            // Convert to lowercase for case-insensitive comparison
            operator = operator.toLowerCase().trim();
            if (!VALID_OPERATORS.contains(operator)) {
                throw new IllegalArgumentException("Invalid operator: " + operator + ". Valid operators are: " + VALID_OPERATORS);
            }
            
            // Delete existing data for this operator - using trim to avoid whitespace issues
            System.out.println("Deleting existing data for operator: " + operator);
            repository.deleteByOperator(operator);
        }

        try (InputStream inputStream = file.getInputStream()) {
            // Read the JSON structure
            Map<String, Object> root = objectMapper.readValue(inputStream, Map.class);
            
            // Check if the structure is an array of groupings or already has a data array
            Object groupingsObj = root.get("groupings");
            List<Map<String, Object>> dataList = null;
            
            if (groupingsObj instanceof List) {
                // This appears to be the complete JSON structure with groupings
                // Extract products from groupings
                List<Map<String, Object>> groupings = (List<Map<String, Object>>) groupingsObj;
                dataList = new ArrayList<>();
                
                for (Map<String, Object> grouping : groupings) {
                    List<Map<String, Object>> productList = (List<Map<String, Object>>) grouping.get("productList");
                    if (productList != null) {
                        // If an operator is specified, filter products to only include matching ones
                        if (operator != null && !operator.isEmpty()) {
                            for (Map<String, Object> product : productList) {
                                String productOperator = (String) product.get("operator");
                                if (productOperator != null && productOperator.toLowerCase().trim().equals(operator)) {
                                    dataList.add(product);
                                }
                            }
                        } else {
                            // If no operator specified, add all products
                            dataList.addAll(productList);
                        }
                    }
                }
            } else {
                // Check if it's a simple data array structure
                dataList = (List<Map<String, Object>>) root.get("data");
                if (dataList == null) {
                    throw new IllegalArgumentException(
                        "JSON must contain either a 'groupings' array or a 'data' array. " +
                        "Your structure should be either: \n" +
                        "{ \n" +
                        "  \"groupings\": [ {...}, {...} ] \n" +
                        "}\n" +
                        "OR\n" +
                        "{ \n" +
                        "  \"data\": [ {...}, {...} ] \n" +
                        "}"
                    );
                }
            }

            int totalRecords = 0;
            List<DynamicExcelData> batch = new ArrayList<>(batchSize);

            for (int i = 0; i < dataList.size(); i++) {
                Map<String, Object> jsonMap = dataList.get(i);
                
                // If operator is specified in the method call, use it
                // Otherwise, try to extract from the JSON data
                String recordOperator = operator;
                if (recordOperator == null || recordOperator.isEmpty()) {
                    recordOperator = (String) jsonMap.get("operator");
                    if (recordOperator != null) {
                        recordOperator = recordOperator.toLowerCase().trim();
                    }
                }

                DynamicExcelData data = new DynamicExcelData();
                data.setSheetName("JsonImport");
                data.setRowNumber(i + 1);
                data.setOperator(recordOperator);
                data.setDataJson(jsonMap);

                batch.add(data);
                totalRecords++;

                if (batch.size() >= batchSize) {
                    repository.saveAll(batch);
                    batch.clear();
                }
            }

            if (!batch.isEmpty()) {
                repository.saveAll(batch);
            }

            return totalRecords;
        }
    }

    public List<DynamicExcelData> getAllData() {
        return repository.findAll();
    }
    
    public List<DynamicExcelData> getDataByOperator(String operator) {
        if (operator == null || operator.isEmpty()) {
            throw new IllegalArgumentException("Operator cannot be empty");
        }
        
        operator = operator.toLowerCase().trim();
        if (!VALID_OPERATORS.contains(operator)) {
            throw new IllegalArgumentException("Invalid operator: " + operator);
        }
        
        return repository.findByOperator(operator);
    }
    
    public double getDataSizeMB(String operator) {
        Long totalBytes = operator != null ? 
            repository.getTotalDataSizeBytes(operator) :
            repository.getTotalDataSizeBytes(null);
            
        if(totalBytes == null) totalBytes = 0L;
        return totalBytes / (1024.0 * 1024.0);
    }
    
    public boolean operatorExists(String operator) {
        if (operator == null || operator.isEmpty()) {
            return false;
        }
        return repository.existsByOperator(operator.toLowerCase().trim());
    }
}