package com.example.PNB.APIs.PNBRepository;

import com.example.PNB.APIs.PNBEntity.ZoneReward;
import com.example.PNB.APIs.PNBEntity.ZoneRewardId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

public interface ZoneRewardRepository extends JpaRepository<ZoneReward, ZoneRewardId> {
    Optional<ZoneReward> findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
        Integer zoneId, Integer hierarchyId, Integer txnType, Long productId);
    
    List<ZoneReward> findByTxnType(Integer txnType);
    List<ZoneReward> findByTxnRange_TxnRangeId(Long txnRangeId);

    // Add bulk delete method
    @Modifying
    @Transactional
    @Query("DELETE FROM ZoneReward z WHERE z.txnRange.txnRangeId = :txnRangeId")
    void deleteByTxnRangeId(@Param("txnRangeId") Long txnRangeId);
}