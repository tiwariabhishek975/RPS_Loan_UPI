package com.example.PNB.APIs.pnbServices;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBLoantableEntity;
import com.example.PNB.APIs.PNBRepository.PNBLoantableRepository;
@Service
public class PNBLoantableService {
	
	
	
	private final PNBLoantableRepository repository;

    @Autowired
    public PNBLoantableService(PNBLoantableRepository repository) {
        this.repository = repository;
    }

    public List<PNBLoantableEntity> getAllData() {
        return repository.findAll();
    }


    public Optional<PNBLoantableEntity> getLoanById(Long id) {
        return repository.findById(id);
    }

    public PNBLoantableEntity saveLoan(PNBLoantableEntity loanEntity) {
        return repository.save(loanEntity);
    }
    
    public boolean deleteLoanById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}


