package com.example.PNB.APIs.PNBEntity;

import javax.persistence.*;
import java.util.Map;

import com.vladmihalcea.hibernate.type.json.JsonType;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;

@Entity
@Table(name = "excel_data") // Make sure this matches your actual table name
@TypeDef(name = "json", typeClass = JsonType.class)
public class DynamicExcelData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "sheet_name")
    private String sheetName;
    
    @Column(name = "row_number")
    private int rowNumber;
    
    @Column(name = "operator")
    private String operator;
    
    @Type(type = "json")
    @Column(name = "data_json", columnDefinition = "jsonb") // Update column name to match database
    private Map<String, Object> dataJson;
    
    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSheetName() {
        return sheetName;
    }

    public void setSheetName(String sheetName) {
        this.sheetName = sheetName;
    }

    public int getRowNumber() {
        return rowNumber;
    }

    public void setRowNumber(int rowNumber) {
        this.rowNumber = rowNumber;
    }
    
    public String getOperator() {
        return operator;
    }
    
    public void setOperator(String operator) {
        this.operator = operator;
    }

    public Map<String, Object> getDataJson() {
        return dataJson;
    }

    public void setDataJson(Map<String, Object> dataJson) {
        this.dataJson = dataJson;
    }
}