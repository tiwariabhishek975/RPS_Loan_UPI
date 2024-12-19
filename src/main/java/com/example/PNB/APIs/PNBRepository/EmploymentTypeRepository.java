package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.EmploymenttypeEntity;
@Repository
public interface EmploymentTypeRepository extends JpaRepository<EmploymenttypeEntity, Long> {
}
