package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
