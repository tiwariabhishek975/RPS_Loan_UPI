package com.example.PNB.APIs.pnbServices;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBCustomerLeadEntity;
import com.example.PNB.APIs.PNBRepository.PNBCustomerLeadRepository;

@Service
public class PNBCustomerLeadService {

    private final PNBCustomerLeadRepository repository;

    @Autowired
    public PNBCustomerLeadService(PNBCustomerLeadRepository repository) {
        this.repository = repository;
    }

    public List<PNBCustomerLeadEntity> getAllData() {
        return repository.findAll();
    }

    public Optional<PNBCustomerLeadEntity> getCustomerLeadById(Long id) {
        return repository.findById(id);
    }

    public PNBCustomerLeadEntity saveCustomerLead(PNBCustomerLeadEntity customerLead) {
        return repository.save(customerLead);
    }

    public boolean deleteCustomerLeadById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}