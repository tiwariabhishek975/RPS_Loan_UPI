package com.example.PNB.APIs.PNBRepository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.PNB.APIs.PNBEntity.HierarchyReward;

public interface HierarchyRewardRepository extends JpaRepository<HierarchyReward, Long> {
    List<HierarchyReward> findByHierarchyLevel(Integer hierarchyLevel); // Fixed generics
}