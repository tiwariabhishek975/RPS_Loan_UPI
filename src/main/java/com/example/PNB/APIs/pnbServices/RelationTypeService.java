package com.example.PNB.APIs.pnbServices;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.RelationTypeEntity;
import com.example.PNB.APIs.PNBRepository.RelationTypeRepository;
import com.example.PNB.APIs.pnbModelFiles.RelationTypeRequest;
import com.example.PNB.APIs.pnbModelFiles.RelationTypeResponse;

@Service
public class RelationTypeService {

    private static final Logger logger = LogManager.getLogger(RelationTypeService.class);

    @Autowired
    private RelationTypeRepository repository;

    public RelationTypeResponse createOrUpdateRelation(RelationTypeRequest request) {
        RelationTypeEntity entity = new RelationTypeEntity();
        entity.setFather(request.getFather());
        entity.setMother(request.getMother());
        entity.setBrother(request.getBrother());
        entity.setSister(request.getSister());
        entity.setSon(request.getSon());
        entity.setHusband(request.getHusband());
        entity.setWife(request.getWife());
        entity.setDaughter(request.getDaughter());
        

        RelationTypeEntity savedEntity = repository.save(entity);
        logger.info("Relation data saved successfully with ID: {}", savedEntity.getId());

        RelationTypeResponse response = new RelationTypeResponse();
        response.setId(savedEntity.getId());
        response.setFather(savedEntity.getFather());
        response.setMother(savedEntity.getMother());
        response.setBrother(savedEntity.getBrother());
        response.setSister(savedEntity.getSister());
        response.setSon(savedEntity.getSon());
        response.setHusband(savedEntity.getHusband());
        response.setWife(savedEntity.getWife());
        response.setDaughter(savedEntity.getDaughter());
        
        response.setMessage("Relation data saved successfully.");

        return response;
    }

    public RelationTypeResponse getRelationById(Long id) {
        Optional<RelationTypeEntity> optionalEntity = repository.findById(id);
        RelationTypeResponse response = new RelationTypeResponse();

        if (optionalEntity.isPresent()) {
            RelationTypeEntity entity = optionalEntity.get();
            response.setId(entity.getId());
            response.setFather(entity.getFather());
            response.setMother(entity.getMother());
            response.setBrother(entity.getBrother());
            response.setSister(entity.getSister());
            response.setSon(entity.getSon());
            response.setHusband(entity.getHusband());
            response.setWife(entity.getWife());
            response.setDaughter(entity.getDaughter());
           
            response.setMessage("Relation data found.");
            logger.info("Relation data retrieved successfully for ID: {}", id);
        } else {
            response.setMessage("Relation data not found.");
            logger.warn("No relation data found for ID: {}", id);
        }

        return response;
    }
}