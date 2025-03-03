package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PNB.APIs.PNBEntity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
