package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.PNB.APIs.PNBEntity.RelationTypeEntity;


@Repository
public interface RelationTypeRepository extends JpaRepository<RelationTypeEntity, Long> {
}