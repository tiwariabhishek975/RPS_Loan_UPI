package com.example.PNB.APIs.PNBRepository;

import com.example.PNB.APIs.PNBEntity.ZoneReward;
import com.example.PNB.APIs.PNBEntity.ZoneRewardId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public interface ZoneRewardRepository extends JpaRepository<ZoneReward, ZoneRewardId> {
    
    // Add new method to find by zone_code
    Optional<ZoneReward> findByZoneCode(Integer zoneCode);

    // Existing methods...
    @Query("SELECT z FROM ZoneReward z WHERE " +
           "z.zoneId = :zoneId AND " +
           "z.hierarchyId = :hierarchyId AND " +
           "z.txnType = :txnType AND " +
           "z.productId = :productId")
    Optional<ZoneReward> findByCompositeKey(
        @Param("zoneId") Integer zoneId,
        @Param("hierarchyId") Integer hierarchyId,
        @Param("txnType") Integer txnType,
        @Param("productId") Long productId
    );

    @Query("SELECT z FROM ZoneReward z WHERE z.txnRangeId = :txnRangeId")
    Optional<ZoneReward> findByTxnRangeId(@Param("txnRangeId") Integer txnRangeId);

    Optional<ZoneReward> findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
        Integer zoneId, Integer hierarchyId, Integer txnType, Long productId);

    List<ZoneReward> findByTxnType(Integer txnType);

    @Modifying
    @Transactional
    @Query("DELETE FROM ZoneReward z WHERE z.txnRangeId = :txnRangeId")
    void deleteByTxnRangeId(@Param("txnRangeId") Integer txnRangeId);
}