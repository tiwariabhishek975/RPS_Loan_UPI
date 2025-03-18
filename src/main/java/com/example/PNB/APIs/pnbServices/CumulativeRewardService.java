package com.example.PNB.APIs.pnbServices;

import com.example.PNB.APIs.dto.RewardResponse;
import com.example.PNB.APIs.dto.ZoneRewardRequest;
import com.example.PNB.APIs.PNBEntity.*;
import com.example.PNB.APIs.PNBRepository.*;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.*;

@Service
@Transactional
public class CumulativeRewardService {
    private final TxnRangeRepository txnRangeRepo;
    private final ZoneRewardRepository zoneRewardRepo;
    private final HierarchyRewardRepository hierarchyRepo;
    private final ProductRepository productRepo;
    private final UserRepository userRepo;

    public CumulativeRewardService(TxnRangeRepository txnRangeRepo,
                                  ZoneRewardRepository zoneRewardRepo,
                                  HierarchyRewardRepository hierarchyRepo,
                                  ProductRepository productRepo,
                                  UserRepository userRepo) {
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.hierarchyRepo = hierarchyRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
    }

    public RewardResponse calculateReward(Long userId, Integer zoneId, Integer hierarchyLevel,
                                        Long productId, Integer txnCount) {
        // 1. Validate user
    	UserMasterEntity user = userRepo.findById(userId)
            .orElseThrow(() -> new RewardException("User not found"));
        if(!user.getZoneCode().equals(zoneId)) 
            throw new RewardException("Zone mismatch");

        // 2. Find transaction range
        TxnRange range = txnRangeRepo.findByTxnCount(txnCount)
            .orElseThrow(() -> new RewardException("No range for count: " + txnCount));

        // 3. Get zone configuration
        ZoneReward zoneReward = zoneRewardRepo
            .findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
                zoneId, hierarchyLevel, 0, productId)
            .orElseThrow(() -> new RewardException("Zone config not found"));

        // 4. Validate product match
        if(!zoneReward.getProduct().getProductId().equals(productId))
            throw new RewardException("Product mismatch");

        // 5. Calculate distribution
        List<HierarchyReward> hierarchyRewards = hierarchyRepo.findByHierarchyLevel(hierarchyLevel);
        validatePercentageSum(hierarchyRewards);
        
        RewardResponse response = new RewardResponse();
        response.setDistribution(calculateDistribution(range.getRewardAmt(), hierarchyRewards));
        response.setUserid(user.getUserid());
        response.setUserName(user.getUserName());
        response.setZoneId(zoneId);
        response.setRole(user.getRole().getRoleName());
        
        return response;
    }

    // Keep all existing validation methods
    private void validatePercentageSum(List<HierarchyReward> rewards) {
        double total = rewards.stream().mapToDouble(HierarchyReward::getRewardPercentage).sum();
        if(Math.abs(total - 100.0) > 0.001) 
            throw new RewardException("Invalid percentage sum: " + total);
    }

    private Map<String, Double> calculateDistribution(Double base, List<HierarchyReward> rewards) {
        Map<String, Double> dist = new LinkedHashMap<>();
        for(HierarchyReward hr : rewards) {
            double amount = base * (hr.getRewardPercentage() / 100);
            dist.put(hr.getRole().getRoleName(), Math.round(amount * 100.0) / 100.0);
        }
        return dist;
    }

    public ZoneReward createZoneReward(ZoneRewardRequest request) {
        // Check existing config
        zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
            request.getZoneId(), request.getHierarchyId(), 0, request.getProductId()
        ).ifPresent(z -> {
            throw new RewardException("Zone reward exists");
        });

        ZoneReward zr = new ZoneReward();
        zr.setZoneId(request.getZoneId());
        zr.setHierarchyId(request.getHierarchyId());
        zr.setTxnType(0);
        zr.setProduct(productRepo.findById(request.getProductId())
            .orElseThrow(() -> new RewardException("Product not found")));
        
        return zoneRewardRepo.save(zr);
    }
    

    public static class RewardException extends RuntimeException {
        public RewardException(String msg) { super(msg); }
    }
}