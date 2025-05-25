package com.example.PNB.APIs.pnbServices;

import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import com.example.PNB.APIs.PNBRepository.DynamicExcelRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ExcelImportService {
    
    private static final Logger logger = LoggerFactory.getLogger(ExcelImportService.class);

    private final DynamicExcelRepository jsonDataRepository;
    private final ObjectMapper objectMapper;

    @Autowired
    public ExcelImportService(DynamicExcelRepository jsonDataRepository, ObjectMapper objectMapper) {
        this.jsonDataRepository = jsonDataRepository;
        this.objectMapper = objectMapper;
    }

    public DynamicExcelData saveJsonFile(MultipartFile file, String operatorName) throws IOException {
        jsonDataRepository.deleteByOperatorName(operatorName);
        String fileName = file.getOriginalFilename();
        JsonNode jsonContent = objectMapper.readTree(file.getInputStream());
        
        DynamicExcelData jsonDataEntity = new DynamicExcelData(fileName, operatorName, jsonContent);
        return jsonDataRepository.save(jsonDataEntity);
    }

    public List<DynamicExcelData> getAllJsonData() {
        return jsonDataRepository.findAll();
    }

    public List<DynamicExcelData> getJsonDataByOperator(String operatorName) {
        return jsonDataRepository.findByOperatorName(operatorName);
    }

    public List<DynamicExcelData> getFilteredData(String operator, String circle, Double searchAmount) {
    List<DynamicExcelData> operatorData = jsonDataRepository.findByOperatorName(operator);
    
    return operatorData.stream()
        .map(data -> {
            JsonNode originalContent = data.getJsonContent();
            if (originalContent == null || originalContent.isNull()) {
                return null;
            }
            
            JsonNode circleFiltered = filterJsonByCircle(originalContent, circle);
            if (circleFiltered == null || circleFiltered.isEmpty()) {
                return null;
            }
            
            JsonNode finalContent = circleFiltered;
            if (searchAmount != null) {
                JsonNode amountFiltered = filterByAmount(circleFiltered, searchAmount);
                if (amountFiltered == null || amountFiltered.isEmpty()) {
                    return null;
                }
                finalContent = amountFiltered;
            }
            
            DynamicExcelData filteredData = new DynamicExcelData();
            filteredData.setId(data.getId());
            filteredData.setFileName(data.getFileName());
            filteredData.setOperatorName(data.getOperatorName());
            filteredData.setUploadTimestamp(data.getUploadTimestamp());
            filteredData.setJsonContent(finalContent);
            return filteredData;
        })
        .filter(Objects::nonNull)
        .collect(Collectors.toList());
}
private JsonNode filterByAmount(JsonNode node, Double amount) {
    if (node.isArray()) return filterArrayByAmount((ArrayNode) node, amount);
    if (node.isObject()) return filterObjectByAmount((ObjectNode) node, amount);
    return null;
}
private JsonNode filterObjectByAmount(ObjectNode object, Double amount) {
    // Check if current object has matching price
    JsonNode priceNode = object.get("price");
    if (priceNode != null && priceNode.isNumber()) {
        if (priceNode.asDouble() == amount) {
            return object;
        }
        return null;
    }
    
    // Check nested fields
    ObjectNode result = objectMapper.createObjectNode();
    object.fields().forEachRemaining(entry -> {
        JsonNode filtered = filterByAmount(entry.getValue(), amount);
        if (filtered != null && !filtered.isEmpty()) {
            result.set(entry.getKey(), filtered);
        }
    });
    return result.size() > 0 ? result : null;
}

private JsonNode filterArrayByAmount(ArrayNode array, Double amount) {
    ArrayNode result = objectMapper.createArrayNode();
    array.forEach(element -> {
        JsonNode filtered = filterByAmount(element, amount);
        if (filtered != null && !filtered.isEmpty()) {
            result.add(filtered);
        }
    });
    return result.size() > 0 ? result : null;
}

   private JsonNode filterJsonByCircle(JsonNode node, String targetCircle) {
        if (node.isArray()) {
            return filterArrayCircle((ArrayNode) node, targetCircle);
        } else if (node.isObject()) {
            return filterObjectCircle((ObjectNode) node, targetCircle);
        }
        return node; // Keep value nodes if parent structure is valid
    }
private JsonNode filterArrayCircle(ArrayNode array, String targetCircle) {
        ArrayNode result = objectMapper.createArrayNode();
        array.forEach(element -> {
            JsonNode filtered = filterJsonByCircle(element, targetCircle);
            if (filtered != null && !filtered.isEmpty()) {
                result.add(filtered);
            }
        });
        return result.size() > 0 ? result : null;
    }
	
	 private JsonNode filterObjectCircle(ObjectNode object, String targetCircle) {
        // Direct circle match check
        JsonNode circleNode = object.get("circle");
        if (circleNode != null) {
            return targetCircle.equalsIgnoreCase(circleNode.asText()) ? object : null;
        }
        
        // Check nested elements for circle match
        if (!hasCircleInHierarchy(object, targetCircle)) {
            return null;
        }
        
        // Preserve all fields while filtering nested content
        ObjectNode result = object.deepCopy();
        result.fields().forEachRemaining(entry -> {
            JsonNode filteredValue = filterJsonByCircle(entry.getValue(), targetCircle);
            result.set(entry.getKey(), filteredValue != null ? filteredValue : objectMapper.nullNode());
        });
        
        return result.size() > 0 ? result : null;
    }
	
    private boolean hasCircleInHierarchy(JsonNode node, String targetCircle) {
        if (node.isObject()) {
            JsonNode circleNode = node.get("circle");
            if (circleNode != null && targetCircle.equalsIgnoreCase(circleNode.asText())) {
                return true;
            }
            return StreamSupport.stream(node.spliterator(), false)
                       .anyMatch(element -> hasCircleInHierarchy(element, targetCircle));
        } 
        if (node.isArray()) {
            return StreamSupport.stream(node.spliterator(), false)
                       .anyMatch(element -> hasCircleInHierarchy(element, targetCircle));
        }
        return false;
    }

    private JsonNode filterJsonBySearch(JsonNode node, String searchTerm) {
        if (node.isArray()) return filterArrayBySearch((ArrayNode) node, searchTerm);
        if (node.isObject()) return filterObjectBySearch((ObjectNode) node, searchTerm);
        return matchesSearch(node, searchTerm) ? node : null;
    }

    private JsonNode filterArrayBySearch(ArrayNode array, String searchTerm) {
        ArrayNode result = objectMapper.createArrayNode();
        array.forEach(element -> {
            JsonNode filtered = filterJsonBySearch(element, searchTerm);
            if (filtered != null && !filtered.isEmpty()) result.add(filtered);
        });
        return result.size() > 0 ? result : null;
    }

    private JsonNode filterObjectBySearch(ObjectNode object, String searchTerm) {
        if (containsSearchTerm(object, searchTerm)) {
            return object;
        }
        
        ObjectNode result = objectMapper.createObjectNode();
        object.fields().forEachRemaining(entry -> {
            JsonNode filtered = filterJsonBySearch(entry.getValue(), searchTerm);
            if (filtered != null && !filtered.isEmpty()) {
                result.set(entry.getKey(), filtered);
            }
        });
        return result.size() > 0 ? result : null;
    }

    private boolean containsSearchTerm(JsonNode node, String searchTerm) {
        if (node.isValueNode()) {
            String value = node.asText("").toLowerCase();
            return value.contains(searchTerm);
        }
        
        if (node.isObject() || node.isArray()) {
            return StreamSupport.stream(node.spliterator(), false)
                       .anyMatch(element -> containsSearchTerm(element, searchTerm));
        }
        
        return false;
    }

    private boolean matchesSearch(JsonNode node, String searchTerm) {
        return containsSearchTerm(node, searchTerm);
    }

    public DynamicExcelData getJsonDataById(Long id) {
        return jsonDataRepository.findById(id).orElse(null);
    }
}