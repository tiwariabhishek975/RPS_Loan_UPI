package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.UserOccupationDetailsL3Entity;
@Repository
public interface UserOccupationDetailsL3Repository extends JpaRepository<UserOccupationDetailsL3Entity, String> {
}
