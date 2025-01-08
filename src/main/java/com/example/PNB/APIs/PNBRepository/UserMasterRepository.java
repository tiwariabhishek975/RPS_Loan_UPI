package com.example.PNB.APIs.PNBRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PNB.APIs.PNBEntity.UserMaster;

public interface UserMasterRepository extends JpaRepository<UserMaster, Long> {
}

