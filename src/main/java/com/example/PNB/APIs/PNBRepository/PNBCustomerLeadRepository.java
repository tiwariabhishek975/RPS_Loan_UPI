package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.PNB.APIs.PNBEntity.PNBCustomerLeadEntity;

public interface PNBCustomerLeadRepository extends JpaRepository<PNBCustomerLeadEntity, Long>{ 

}
