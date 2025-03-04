package com.example.PNB.APIs.PNBRepository;

import com.example.PNB.APIs.PNBEntity.TxnRange;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TxnRangeRepository extends JpaRepository<TxnRange, Long> {
    Optional<TxnRange> findByTxnCount(Integer txnCount);
    List<TxnRange> findByMinAmtLessThanEqualAndMaxAmtGreaterThanEqual(Double min, Double max);
}