package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UserAssetDetailsL5Entity;

@Repository
public interface UserAssetDetailsL5Repository extends JpaRepository<UserAssetDetailsL5Entity, String> {
    
}
