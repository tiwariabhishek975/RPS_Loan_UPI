package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UserUpdateDetailsL6Entity;

@Repository
public interface UserUpdateDetailsL6Repository extends JpaRepository<UserUpdateDetailsL6Entity, Long> {
    Optional<UserUpdateDetailsL6Entity> findByKamIdAndMobileNumber(Integer kamId, String mobileNumber);
    Optional<UserUpdateDetailsL6Entity> findByMobileNumber(String mobileNumber);
}