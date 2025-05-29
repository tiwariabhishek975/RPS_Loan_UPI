package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.EmploymenttypeEntity;
@Repository
public interface EmploymentTypeRepository extends JpaRepository<EmploymenttypeEntity, Long> {
}
