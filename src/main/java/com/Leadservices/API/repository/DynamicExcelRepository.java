 package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.DynamicExcelData;

import java.util.List;

@Repository
public interface DynamicExcelRepository extends JpaRepository<DynamicExcelData, Long> {
    List<DynamicExcelData> findByOperatorName(String operatorName);
    void deleteByOperatorName(String operatorName);
}