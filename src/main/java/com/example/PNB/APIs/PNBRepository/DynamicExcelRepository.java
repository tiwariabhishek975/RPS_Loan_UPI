package com.example.PNB.APIs.PNBRepository;

import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DynamicExcelRepository extends JpaRepository<DynamicExcelData, Long> {
    // Find all data for a specific operator - using LOWER for case insensitivity
    @Query("SELECT d FROM DynamicExcelData d WHERE LOWER(d.operator) = LOWER(:operator)")
    List<DynamicExcelData> findByOperator(@Param("operator") String operator);
    
    // Delete all data for a specific operator - using LOWER for case insensitivity
    @Modifying
    @Query("DELETE FROM DynamicExcelData d WHERE LOWER(d.operator) = LOWER(:operator)")
    void deleteByOperator(@Param("operator") String operator);
    
    // Check if an operator exists - using LOWER for case insensitivity
    @Query("SELECT CASE WHEN COUNT(d) > 0 THEN true ELSE false END FROM DynamicExcelData d WHERE LOWER(d.operator) = LOWER(:operator)")
    boolean existsByOperator(@Param("operator") String operator);
    
    @Query(value = "SELECT SUM(pg_column_size(data_json)) FROM excel_data" +
            " WHERE (:operator IS NULL OR LOWER(operator) = LOWER(:operator))",
            nativeQuery = true)
    Long getTotalDataSizeBytes(@Param("operator") String operator);
}