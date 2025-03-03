package com.example.PNB.APIs.PNBRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PNB.APIs.PNBEntity.Transaction;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t JOIN t.userMasterEntity u " +
           "WHERE t.transactionOn BETWEEN :fromDate AND :toDate " +
           "AND (:kamId IS NULL OR u.asmId = :kamId)")
    Page<Transaction> findFilteredTransactions(Date fromDate, Date toDate, String kamId, Pageable pageable);
  //new repository
    Optional<Transaction> findByTransactionId(Long transactionId);
}
