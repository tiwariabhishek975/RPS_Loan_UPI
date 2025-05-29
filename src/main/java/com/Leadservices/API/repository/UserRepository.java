package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.UserMasterEntity;

public interface UserRepository extends JpaRepository<UserMasterEntity, Long> {
}
