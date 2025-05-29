package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.RelationTypeEntity;


@Repository
public interface RelationTypeRepository extends JpaRepository<RelationTypeEntity, Long> {
}