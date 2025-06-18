package com.Leadservices.API.repository;

import com.Leadservices.API.entity.Merchant;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    Optional<Merchant> findByEmail(String email);
    boolean existsByEmail(String email);
    
    @Query("SELECT m.id FROM Merchant m")
    List<Long> findAllMerchantIds();
}