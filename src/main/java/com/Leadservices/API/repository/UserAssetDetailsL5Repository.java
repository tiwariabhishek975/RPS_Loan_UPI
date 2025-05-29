package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UserAssetDetailsL5Entity;

@Repository
public interface UserAssetDetailsL5Repository extends JpaRepository<UserAssetDetailsL5Entity, String> {
    
}
