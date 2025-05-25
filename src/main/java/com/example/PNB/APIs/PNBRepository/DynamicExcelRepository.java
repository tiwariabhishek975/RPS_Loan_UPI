 package com.example.PNB.APIs.PNBRepository;

import com.example.PNB.APIs.PNBEntity.DynamicExcelData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DynamicExcelRepository extends JpaRepository<DynamicExcelData, Long> {
    List<DynamicExcelData> findByOperatorName(String operatorName);
    void deleteByOperatorName(String operatorName);
}