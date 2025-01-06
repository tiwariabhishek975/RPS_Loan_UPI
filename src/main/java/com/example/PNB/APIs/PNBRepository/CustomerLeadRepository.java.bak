package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.CustomerLeadEntity;
@Repository
public interface CustomerLeadRepository extends JpaRepository<CustomerLeadEntity, Long> {
    boolean existsByMobileNumber(String mobileNumber);

    Optional<CustomerLeadEntity> findByMobileNumber(String mobileNumber);
}