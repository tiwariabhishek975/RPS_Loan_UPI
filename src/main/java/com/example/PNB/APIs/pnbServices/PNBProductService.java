package com.example.PNB.APIs.pnbServices;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.PNB.APIs.PNBEntity.PNBProductEntity;
import com.example.PNB.APIs.PNBRepository.PNBProductRepository;

@Service
public class PNBProductService {
	private final PNBProductRepository pnbproductRepository;

    @Autowired
    public PNBProductService(PNBProductRepository pnbproductRepository) {
        this.pnbproductRepository = pnbproductRepository;
    }

    public List<PNBProductEntity> getAllData() {
        return pnbproductRepository.findAll();
    }
    
    
    
    public Optional<PNBProductEntity> getProductById(Long id) {
        return pnbproductRepository.findById(id);
    }
    
    
    
    
 // Method to save a new product
    public PNBProductEntity saveProduct(PNBProductEntity product) {
        return pnbproductRepository.save(product);
    }
    
    
 // Method to delete a product by ID
    public boolean deleteProductById(Long id) {
        if (pnbproductRepository.existsById(id)) {
            pnbproductRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    

    
}