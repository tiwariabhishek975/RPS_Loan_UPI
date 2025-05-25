package com.example.PNB.APIs.PNBEntity;

import com.fasterxml.jackson.databind.JsonNode;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "json_data_store")
@TypeDef(name = "jsonb", typeClass = com.vladmihalcea.hibernate.type.json.JsonBinaryType.class)
public class DynamicExcelData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "operator_name")
    private String operatorName;

    @Column(name = "upload_timestamp")
    private LocalDateTime uploadTimestamp;

    @Type(type = "jsonb")
    @Column(columnDefinition = "jsonb")
    private JsonNode jsonContent;

    // Constructors
    public DynamicExcelData() {
        this.uploadTimestamp = LocalDateTime.now();
    }

    public DynamicExcelData(String fileName, String operatorName, JsonNode jsonContent) {
        this.fileName = fileName;
        this.operatorName = operatorName;
        this.jsonContent = jsonContent;
        this.uploadTimestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public LocalDateTime getUploadTimestamp() {
        return uploadTimestamp;
    }

    public void setUploadTimestamp(LocalDateTime uploadTimestamp) {
        this.uploadTimestamp = uploadTimestamp;
    }

    public JsonNode getJsonContent() {
        return jsonContent;
    }

    public void setJsonContent(JsonNode jsonContent) {
        this.jsonContent = jsonContent;
    }
    
}