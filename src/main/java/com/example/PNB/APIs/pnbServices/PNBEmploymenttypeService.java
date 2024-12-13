package com.example.PNB.APIs.pnbServices;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBEmploymenttypeEntity;
import com.example.PNB.APIs.PNBRepository.PNBEmploymenttypeRepository;

@Service
public class PNBEmploymenttypeService {

	
	private final PNBEmploymenttypeRepository pnbEmploymenttypeRepository;

    @Autowired
    public PNBEmploymenttypeService(PNBEmploymenttypeRepository pnbEmploymenttypeRepository) {
        this.pnbEmploymenttypeRepository = pnbEmploymenttypeRepository;
    }

    // Retrieve all employment type
    public List<PNBEmploymenttypeEntity> getAllData() {
        return pnbEmploymenttypeRepository.findAll();
    }

 // Retrieve an employment type by ID
    public Optional<PNBEmploymenttypeEntity> getEmploymentById(Long id) {
        return pnbEmploymenttypeRepository.findById(id);
    }

 // Save a new employment type
    public PNBEmploymenttypeEntity saveEmployment(PNBEmploymenttypeEntity employment) {
        return pnbEmploymenttypeRepository.save(employment);
    }    
    // Delete a employment type by ID
    public boolean deleteEmploymentById(Long id) {
        if (pnbEmploymenttypeRepository.existsById(id)) {
        	pnbEmploymenttypeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
