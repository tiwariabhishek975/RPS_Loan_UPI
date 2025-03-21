package com.example.PNB.APIs.pnbServices;

import com.example.PNB.APIs.dto.ConfigZoneRewardRequest;
import com.example.PNB.APIs.dto.RewardResponse;
import com.example.PNB.APIs.dto.TxnRangeRequest;
import com.example.PNB.APIs.dto.TxnRangeResponse;
import com.example.PNB.APIs.dto.ZoneRewardRequest;
import com.example.PNB.APIs.dto.ConfigZoneRewardRequest.TxnRangeEntry;
import com.example.PNB.APIs.pnbServices.PerTransactionRewardService.RewardException;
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
    
    //configuration
    
    public void updateConfigZoneReward(ConfigZoneRewardRequest request) {
        Product product = productRepo.findById(request.getProductId())
            .orElseThrow(() -> new RewardException("Product not found: " + request.getProductId()));

        ZoneReward zoneReward = zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
                request.getZoneId(),
                request.getHierarchyId(),
                0, // txn_type=0
                request.getProductId())
            .orElseThrow(() -> new RewardException("Zone reward configuration not found"));

        Integer txnRangeId = zoneReward.getTxnRangeId();

        txnRangeRepo.deleteByTxnRangeId(txnRangeId);

        validateRanges(request.getTxnRanges());
        for (ConfigZoneRewardRequest.TxnRangeEntry entry : request.getTxnRanges()) {
            TxnRange range = new TxnRange();
            range.setMinAmt(entry.getMinAmt());
            range.setMaxAmt(entry.getMaxAmt());
            range.setRewardAmt(entry.getRewardAmt());
            range.setTxnRangeId(txnRangeId);
            txnRangeRepo.save(range);
        }
    }
    
    private void validateRanges(List<TxnRangeEntry> list) {
        for (TxnRangeEntry entry : list) {
            if (entry.getMinAmt() >= entry.getMaxAmt()) {
                throw new RewardException("Invalid range: minAmt must be less than maxAmt");
            }
        }
        
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                TxnRangeEntry a = list.get(i);
                TxnRangeEntry b = list.get(j);
                if (rangesOverlap(a, b)) {
                    throw new RewardException("Overlapping ranges detected: [" + 
                        a.getMinAmt() + "-" + a.getMaxAmt() + "] and [" + 
                        b.getMinAmt() + "-" + b.getMaxAmt() + "]");
                }
            }
        }
    }

    private boolean rangesOverlap(TxnRangeEntry a, TxnRangeEntry b) {
        return a.getMinAmt() < b.getMaxAmt() && a.getMaxAmt() > b.getMinAmt();
    }

    public TxnRange createTxnRange(TxnRangeRequest request) {
        validateRangeOverlap(request.getMinAmt(), request.getMaxAmt());
        TxnRange range = new TxnRange();
        range.setMinAmt(request.getMinAmt());
        range.setMaxAmt(request.getMaxAmt());
        range.setRewardAmt(request.getRewardAmt());
        return txnRangeRepo.save(range);
    }

    private void validateRangeOverlap(Double newMin, Double newMax) {
        List<TxnRange> existingRanges = txnRangeRepo.findAll();
        for (TxnRange existing : existingRanges) {
            if (newMin <= existing.getMaxAmt() && newMax >= existing.getMinAmt()) {
                throw new RewardException("New range overlaps with existing range: " 
                                        + existing.getMinAmt() + "-" + existing.getMaxAmt());
            }
        }
    }
    
    public TxnRangeResponse updateTxnRangeAndZoneReward(Long id, TxnRangeRequest request) {
        TxnRange existingTxnRange = txnRangeRepo.findById(id)
            .orElseThrow(() -> new RewardException("TxnRange not found"));

        existingTxnRange.setMinAmt(request.getMinAmt());
        existingTxnRange.setMaxAmt(request.getMaxAmt());
        existingTxnRange.setRewardAmt(request.getRewardAmt());
        TxnRange updatedTxnRange = txnRangeRepo.save(existingTxnRange);

        updateZoneReward(id, request, updatedTxnRange);
        return buildResponse(updatedTxnRange, request);
    }

    private void updateZoneReward(Long id, TxnRangeRequest request, TxnRange txnRange) {
        zoneRewardRepo.deleteByTxnRangeId(txnRange.getTxnRangeId());
        
        Product product = productRepo.findById(request.getProductId())
            .orElseThrow(() -> new RewardException("Product not found"));
        
        ZoneReward newZoneReward = new ZoneReward();
        newZoneReward.setZoneId(request.getZoneId());
        newZoneReward.setHierarchyId(request.getHierarchyId());
        newZoneReward.setTxnType(0); // txn_type=0
        newZoneReward.setProduct(product);
        newZoneReward.setProductId(product.getProductId());
        newZoneReward.setTxnRangeId(txnRange.getTxnRangeId());
        zoneRewardRepo.save(newZoneReward);
    }

    private TxnRangeResponse buildResponse(TxnRange txnRange, TxnRangeRequest request) {
        TxnRangeResponse response = new TxnRangeResponse();
        response.setId(txnRange.getId());
        response.setMinAmt(txnRange.getMinAmt());
        response.setMaxAmt(txnRange.getMaxAmt());
        response.setRewardAmt(txnRange.getRewardAmt());
        response.setProductId(request.getProductId());
        response.setZoneId(request.getZoneId());
        response.setHierarchyId(request.getHierarchyId());
        return response;
    }

    
    

    
    //configuration
    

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