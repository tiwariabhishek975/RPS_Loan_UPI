package com.Leadservices.API.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Leadservices.API.entity.HierarchyReward;

public interface HierarchyRewardRepository extends JpaRepository<HierarchyReward, Long> {
    List<HierarchyReward> findByHierarchyLevel(Integer hierarchyLevel); // Fixed generics
}