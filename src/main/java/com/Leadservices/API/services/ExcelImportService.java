package com.Leadservices.API.services;

import com.Leadservices.API.entity.DynamicExcelData;
import com.Leadservices.API.repository.DynamicExcelRepository;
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
import java.util.*;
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
        Set<String> targetCircleTokens = normalizeAndSplitCircle(circle);
        
        return operatorData.stream()
            .map(data -> {
                JsonNode originalContent = data.getJsonContent();
                if (originalContent == null || originalContent.isNull()) {
                    return null;
                }
                
                JsonNode circleFiltered = filterJsonByCircle(originalContent, targetCircleTokens);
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

    private Set<String> normalizeAndSplitCircle(String circle) {
        if (circle == null || circle.trim().isEmpty()) {
            return Collections.emptySet();
        }
        String normalized = circle.toLowerCase()
            .replaceAll("\\band\\b", " ")
            .replaceAll("[^a-z0-9\\s]", "")
            .replaceAll("\\s+", " ")
            .trim();
        if (normalized.isEmpty()) {
            return Collections.emptySet();
        }
        String[] tokens = normalized.split("\\s+");
        return new HashSet<>(Arrays.asList(tokens));
    }

    private JsonNode filterJsonByCircle(JsonNode node, Set<String> targetTokens) {
        if (targetTokens.isEmpty()) return node;
        if (node.isArray()) return filterArrayCircle((ArrayNode) node, targetTokens);
        if (node.isObject()) return filterObjectCircle((ObjectNode) node, targetTokens);
        return node;
    }

    private JsonNode filterArrayCircle(ArrayNode array, Set<String> targetTokens) {
        ArrayNode result = objectMapper.createArrayNode();
        array.forEach(element -> {
            JsonNode filtered = filterJsonByCircle(element, targetTokens);
            if (filtered != null && !filtered.isEmpty()) {
                result.add(filtered);
            }
        });
        return result.size() > 0 ? result : null;
    }
    
    
    private JsonNode filterObjectCircle(ObjectNode object, Set<String> targetTokens) {
        
        if (object.has("groupings")) {
            return filterGroupingByCircle(object, targetTokens);
        }
        
        
        JsonNode circleNode = object.get("circle");
        if (circleNode != null && circleNode.isTextual()) {
            Set<String> storedTokens = normalizeAndSplitCircle(circleNode.asText());
            if (storedTokens.containsAll(targetTokens)) {
                return object;
            }
            return null;
        }
        
        
        ObjectNode result = objectMapper.createObjectNode();
        object.fields().forEachRemaining(entry -> {
            JsonNode filteredValue = filterJsonByCircle(entry.getValue(), targetTokens);
            if (filteredValue != null && !filteredValue.isEmpty()) {
                result.set(entry.getKey(), filteredValue);
            }
        });
        return result.size() > 0 ? result : null;
    }
    
  
    private JsonNode filterGroupingByCircle(ObjectNode grouping, Set<String> targetTokens) {
        JsonNode groupingsNode = grouping.get("groupings");
        if (!groupingsNode.isArray()) return grouping;
        
        ArrayNode groupingsArray = (ArrayNode) groupingsNode;
        ArrayNode filteredGroupings = objectMapper.createArrayNode();
        
        groupingsArray.forEach(group -> {
            if (group.isObject()) {
                ObjectNode groupObj = (ObjectNode) group;
                JsonNode productList = groupObj.get("productList");
                
                if (productList != null && productList.isArray()) {
                    ArrayNode filteredProducts = filterProductListByCircle((ArrayNode) productList, targetTokens);
                    if (filteredProducts != null && filteredProducts.size() > 0) {
                        ObjectNode newGroup = groupObj.deepCopy();
                        newGroup.set("productList", filteredProducts);
                        filteredGroupings.add(newGroup);
                    }
                } else {
                    
                    filteredGroupings.add(group.deepCopy());
                }
            }
        });
        
        if (filteredGroupings.size() > 0) {
            ObjectNode result = grouping.deepCopy();
            result.set("groupings", filteredGroupings);
            return result;
        }
        
        return null;
    }
    
   
    private ArrayNode filterProductListByCircle(ArrayNode productList, Set<String> targetTokens) {
        ArrayNode result = objectMapper.createArrayNode();
        productList.forEach(product -> {
            if (product.isObject()) {
                ObjectNode productObj = (ObjectNode) product;
                JsonNode circleNode = productObj.get("circle");
                if (circleNode != null && circleNode.isTextual()) {
                    Set<String> storedTokens = normalizeAndSplitCircle(circleNode.asText());
                    if (storedTokens.containsAll(targetTokens)) {
                        result.add(product);
                    }
                }
            }
        });
        return result.size() > 0 ? result : null;
    }

    private boolean hasCircleInHierarchy(JsonNode node, Set<String> targetTokens) {
        if (node.isObject()) {
            JsonNode circleNode = node.get("circle");
            if (circleNode != null && circleNode.isTextual()) {
                Set<String> storedTokens = normalizeAndSplitCircle(circleNode.asText());
                if (storedTokens.containsAll(targetTokens)) {
                    return true;
                }
            }
            return StreamSupport.stream(node.spliterator(), false)
                       .anyMatch(element -> hasCircleInHierarchy(element, targetTokens));
        } 
        if (node.isArray()) {
            return StreamSupport.stream(node.spliterator(), false)
                       .anyMatch(element -> hasCircleInHierarchy(element, targetTokens));
        }
        return false;
    }

    private JsonNode filterByAmount(JsonNode node, Double amount) {
        if (node.isArray()) return filterArrayByAmount((ArrayNode) node, amount);
        if (node.isObject()) return filterObjectByAmount((ObjectNode) node, amount);
        return null;
    }
    
    private JsonNode filterObjectByAmount(ObjectNode object, Double amount) {
        
        if (object.has("groupings")) {
            return filterGroupingByAmount(object, amount);
        }
        
        
        JsonNode priceNode = object.get("price");
        if (priceNode != null && priceNode.isNumber()) {
            if (priceNode.asDouble() == amount) {
                return object;
            }
            return null;
        }
        
       
        ObjectNode result = objectMapper.createObjectNode();
        object.fields().forEachRemaining(entry -> {
            JsonNode filtered = filterByAmount(entry.getValue(), amount);
            if (filtered != null && !filtered.isEmpty()) {
                result.set(entry.getKey(), filtered);
            }
        });
        return result.size() > 0 ? result : null;
    }

    private JsonNode filterGroupingByAmount(ObjectNode grouping, Double amount) {
        JsonNode groupingsNode = grouping.get("groupings");
        if (!groupingsNode.isArray()) return grouping;
        
        ArrayNode groupingsArray = (ArrayNode) groupingsNode;
        ArrayNode filteredGroupings = objectMapper.createArrayNode();
        
        groupingsArray.forEach(group -> {
            if (group.isObject()) {
                ObjectNode groupObj = (ObjectNode) group;
                JsonNode productList = groupObj.get("productList");
                
                if (productList != null && productList.isArray()) {
                    ArrayNode filteredProducts = objectMapper.createArrayNode();
                    
                    productList.forEach(product -> {
                        JsonNode productPrice = product.get("price");
                        if (productPrice != null && productPrice.isNumber() && 
                            productPrice.asDouble() == amount) {
                            filteredProducts.add(product);
                        }
                    });
                    
                    if (filteredProducts.size() > 0) {
                        ObjectNode newGroup = groupObj.deepCopy();
                        newGroup.set("productList", filteredProducts);
                        filteredGroupings.add(newGroup);
                    }
                }
            }
        });
        
        if (filteredGroupings.size() > 0) {
            ObjectNode result = grouping.deepCopy();
            result.set("groupings", filteredGroupings);
            return result;
        }
        
        return null;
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