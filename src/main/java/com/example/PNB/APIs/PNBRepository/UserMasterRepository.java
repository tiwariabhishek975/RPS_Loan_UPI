package com.example.PNB.APIs.PNBRepository;

import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.UserMasterEntity;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMasterEntity, Long> {
    Optional<UserMasterEntity> findByMobileNo(String mobileNo);
}