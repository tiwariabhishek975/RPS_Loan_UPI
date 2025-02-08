package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;

import java.util.Optional;

public interface UserMasterRepository extends JpaRepository<UserMasterEntity, Long> {

    @Query("SELECT u.state FROM UserMasterEntity u WHERE u.state = :stateId")
    Optional<String> findStateById(@Param("stateId") String stateId);
    
    @Query("SELECT u, s.stateName FROM UserMasterEntity u INNER JOIN StateMasterEntity s ON u.state = s.stateName WHERE u.userid = :userId")
    Optional<Object[]> findUserWithStateName(@Param("userId") Long userId);

}

