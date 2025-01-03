package com.example.PNB.APIs.PNBRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.pnbModelFiles.Transaction;

import java.util.Date;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t JOIN t.userMaster u " +
            "WHERE t.transactionOn BETWEEN :fromDate AND :toDate " +
            "AND (:kamId IS NULL OR u.asmId = :kamId)")
    Page<Transaction> findFilteredTransactions(Date fromDate, Date toDate, String kamId, Pageable pageable); // Changed kamId to String
}
//chnage