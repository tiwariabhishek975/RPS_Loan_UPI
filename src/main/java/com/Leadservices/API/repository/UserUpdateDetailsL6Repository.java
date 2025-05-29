package com.Leadservices.API.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UserUpdateDetailsL6Entity;

@Repository
public interface UserUpdateDetailsL6Repository extends JpaRepository<UserUpdateDetailsL6Entity, Long> {
    Optional<UserUpdateDetailsL6Entity> findByKamIdAndMobileNumber(Integer kamId, String mobileNumber);
    Optional<UserUpdateDetailsL6Entity> findByMobileNumber(String mobileNumber);
}