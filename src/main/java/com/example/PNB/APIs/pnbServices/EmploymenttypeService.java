package com.example.PNB.APIs.pnbServices;

import java.security.Timestamp;

import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.EmploymenttypeEntity;
import com.example.PNB.APIs.PNBRepository.EmploymentTypeRepository;

@Service
public class EmploymenttypeService {

    private static final Logger logger = LogManager.getLogger(EmploymenttypeService.class);

    @Autowired
    private EmploymentTypeRepository employmentTypeRepository;

    public List<EmploymenttypeEntity> getAllEmploymentTypes() {
        logger.info("Fetching all employment types.");
        return employmentTypeRepository.findAll();
    }

    public Optional<EmploymenttypeEntity> getEmploymentTypeById(Long id) {
        logger.info("Fetching employment type by ID: {}", id);
        return employmentTypeRepository.findById(id);
    }
    
    
    public EmploymenttypeEntity saveEmploymentType(EmploymenttypeEntity request) {
        try {
            logger.info("Saving new employment type: {}", request);
            EmploymenttypeEntity entity = new EmploymenttypeEntity();
            entity.setSalaried(request.getSalaried());
            entity.setSelfEmployedProfessional(request.getSelfEmployedProfessional());
            entity.setSelfEmployedNonPro(request.getSelfEmployedNonPro());

            return employmentTypeRepository.save(entity);
        } catch (Exception e) {
            logger.error("Error saving employment type", e);
            throw new RuntimeException("Failed to save employment type.");
        }
}
}