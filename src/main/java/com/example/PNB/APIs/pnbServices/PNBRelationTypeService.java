package com.example.PNB.APIs.pnbServices;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBRelationTypeEntity;
import com.example.PNB.APIs.PNBRepository.PNBRelationTypeRepository;

@Service
public class PNBRelationTypeService {
	
	
	private final PNBRelationTypeRepository pnbRelationTypeRepository;

    @Autowired
    public PNBRelationTypeService(PNBRelationTypeRepository pnbRelationTypeRepository) {
        this.pnbRelationTypeRepository = pnbRelationTypeRepository;
    }

    // Retrieve all Resident types
    public List<PNBRelationTypeEntity> getAllData() {
        return pnbRelationTypeRepository.findAll();
    }

    // Retrieve a Resident type by ID
    public Optional<PNBRelationTypeEntity> getRelationById(Long id) {
        return pnbRelationTypeRepository.findById(id);
    }

    // Save a new resident type
    public PNBRelationTypeEntity saveRelation(PNBRelationTypeEntity relation) {
        return pnbRelationTypeRepository.save(relation); // Fixed repository instance
    }

    // Delete a resident type by ID
    public boolean deleteRelationById(Long id) {
        if (pnbRelationTypeRepository.existsById(id)) {
        	pnbRelationTypeRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
