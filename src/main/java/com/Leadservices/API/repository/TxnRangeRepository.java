package com.Leadservices.API.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Leadservices.API.entity.TxnRange;

import java.util.List;
import java.util.Optional;

public interface TxnRangeRepository extends JpaRepository<TxnRange, Long> {
    //List<TxnRange> findByTxnRangeId(Integer txnRangeId);
    Optional<TxnRange> findByTxnCount(Integer txnCount);
    List<TxnRange> findByMinAmtLessThanEqualAndMaxAmtGreaterThanEqual(Double min, Double max);
    List<TxnRange> findByTxnRangeId(Integer txnRangeId);
    void deleteByTxnRangeId(Integer txnRangeId);
}

// 