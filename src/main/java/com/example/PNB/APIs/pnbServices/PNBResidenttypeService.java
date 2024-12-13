package com.example.PNB.APIs.pnbServices;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBResidenttypeEntity;
import com.example.PNB.APIs.PNBRepository.PNBResidenttypeRepository;
@Service
public class PNBResidenttypeService {
	
	
	private final PNBResidenttypeRepository pnbResidenttypeRepository;

    @Autowired
    public PNBResidenttypeService(PNBResidenttypeRepository pnbResidenttypeRepository) {
        this.pnbResidenttypeRepository = pnbResidenttypeRepository;
    }

    // Retrieve all Resident types
    public List<PNBResidenttypeEntity> getAllData() {
        return pnbResidenttypeRepository.findAll();
    }

    // Retrieve a Resident type by ID
    public Optional<PNBResidenttypeEntity> getResidentById(Long id) {
        return pnbResidenttypeRepository.findById(id);
    }

    // Save a new resident type
    public PNBResidenttypeEntity saveResident(PNBResidenttypeEntity resident) {
        return pnbResidenttypeRepository.save(resident); // Fixed repository instance
    }

    // Delete a resident type by ID
    public boolean deleteResidentById(Long id) {
        if (pnbResidenttypeRepository.existsById(id)) {
        	pnbResidenttypeRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
