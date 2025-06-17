package com.Leadservices.API.repository;

import com.Leadservices.API.entity.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PartnerRepository extends JpaRepository<Partner, Long> {
    // Match actual column name in database
    Optional<Partner> findByContactPhone(String contactPhone);
    Optional<Partner> findByContactEmail(String contactEmail);
}