package com.Leadservices.API.repository;

import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UserMasterEntity;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMasterEntity, Long> {
    Optional<UserMasterEntity> findByMobileNo(String mobileNo);
}