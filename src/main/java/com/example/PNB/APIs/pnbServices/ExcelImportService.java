package com.example.PNB.APIs.pnbServices;

import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import com.example.PNB.APIs.PNBRepository.DynamicExcelRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ExcelImportService {

    private final DynamicExcelRepository jsonDataRepository;
    private final ObjectMapper objectMapper;

    @Autowired
    public ExcelImportService(DynamicExcelRepository jsonDataRepository, ObjectMapper objectMapper) {
        this.jsonDataRepository = jsonDataRepository;
        this.objectMapper = objectMapper;
    }

    public DynamicExcelData saveJsonFile(MultipartFile file, String operatorName) throws IOException {
        // Delete existing data for this operator
        jsonDataRepository.deleteByOperatorName(operatorName);
        
        // Save new data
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

    public DynamicExcelData getJsonDataById(Long id) {
        return jsonDataRepository.findById(id).orElse(null);
    }
}
