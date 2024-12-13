package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBRelationTypeEntity;


@Service
public interface PNBRelationTypeRepository extends JpaRepository<PNBRelationTypeEntity, Long> { 

}
