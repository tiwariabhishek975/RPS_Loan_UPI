package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.UserMasterEntity;

public interface UserRepository extends JpaRepository<UserMasterEntity, Long> {
}
