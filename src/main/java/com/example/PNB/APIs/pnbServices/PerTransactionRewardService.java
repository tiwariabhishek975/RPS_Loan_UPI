 package com.example.PNB.APIs.pnbServices;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.example.PNB.APIs.dto.*;
import com.example.PNB.APIs.dto.ConfigZoneRewardRequest.TxnRangeEntry;
import com.example.PNB.APIs.PNBEntity.*;
import com.example.PNB.APIs.PNBRepository.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
@Transactional
public class PerTransactionRewardService {

    private final TxnRangeRepository txnRangeRepo;
    private final ZoneRewardRepository zoneRewardRepo;
    private final HierarchyRewardRepository hierarchyRepo;
    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final RewardTransactionRepository rewardTransactionRepo;
    private final TransactionRepository transactionRepo;

    public PerTransactionRewardService(
        TxnRangeRepository txnRangeRepo,
        ZoneRewardRepository zoneRewardRepo,
        HierarchyRewardRepository hierarchyRepo,
        ProductRepository productRepo,
        UserRepository userRepo,
        RewardTransactionRepository rewardTransactionRepo,
        TransactionRepository transactionRepo
    ) {
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.hierarchyRepo = hierarchyRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.rewardTransactionRepo = rewardTransactionRepo;
        this.transactionRepo = transactionRepo;
    }

   public void updateConfigZoneReward(ConfigZoneRewardRequest request) {
    Product product = productRepo.findById(request.getProductId())
        .orElseThrow(() -> new RewardException("Product not found: " + request.getProductId()));

    // Hardcode txnType=1 for per-transaction configurations
    ZoneReward zoneReward = zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
            request.getZoneId(),
            request.getHierarchyId(),
            1, // Hardcoded txnType
            request.getProductId())
        .orElseThrow(() -> new RewardException("Zone reward configuration not found for the given parameters"));

    Integer txnRangeId = zoneReward.getTxnRangeId();

    txnRangeRepo.deleteByTxnRangeId(txnRangeId);

    validateRanges(request.getTxnRanges());
    for (TxnRangeEntry entry : request.getTxnRanges()) {
        TxnRange range = new TxnRange();
        range.setMinAmt(entry.getMinAmt());
        range.setMaxAmt(entry.getMaxAmt());
        range.setRewardAmt(entry.getRewardAmt());
        range.setTxnRangeId(txnRangeId);
        txnRangeRepo.save(range);
    }
}
    private Integer generateFixedTxnRangeId(Integer zoneId, Integer hierarchyId, 
                                           Long productId) {
        return Math.abs(Objects.hash(zoneId, hierarchyId, productId));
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

    public RewardResponse calculateReward(Long userid, Integer zoneId, Integer hierarchyLevel,
            Long productId, Double tranAmount) {
        UserMasterEntity userMasterEntity = userRepo.findById(userid)
                .orElseThrow(() -> new RewardException("User not found: " + userid));
        if (!userMasterEntity.getZoneCode().equals(zoneId)) {
            throw new RewardException("User zone mismatch. User belongs to zone: " + userMasterEntity.getZoneCode());
        }
        validateInput(zoneId, hierarchyLevel, productId, tranAmount);

        ZoneReward zoneReward = zoneRewardRepo.findByZoneCode(zoneId)
                .orElseThrow(() -> new RewardException("Zone config not found for zone code: " + zoneId));

        if (!zoneReward.getProductId().equals(productId)) {
            throw new RewardException("Product ID mismatch with zone reward configuration");
        }

        List<TxnRange> possibleRanges = txnRangeRepo.findByTxnRangeId(zoneReward.getTxnRangeId());
        List<TxnRange> txnRanges = possibleRanges.stream()
                .filter(range -> tranAmount >= range.getMinAmt() && tranAmount <= range.getMaxAmt())
                .collect(Collectors.toList());

        if (txnRanges.isEmpty()) {
            throw new RewardException("No matching range found for amount: " + tranAmount);
        } else if (txnRanges.size() > 1) {
            throw new RewardException("Multiple ranges found for amount: " + tranAmount + ". Ensure ranges are non-overlapping.");
        }
        TxnRange txnRange = txnRanges.get(0);

        List<HierarchyReward> hierarchyRewards = hierarchyRepo.findByHierarchyLevel(zoneReward.getHierarchyId());
        validatePercentageSum(hierarchyRewards);
        Map<String, Double> distribution = calculateDistribution(txnRange.getRewardAmt(), hierarchyRewards);
        
        RewardResponse response = new RewardResponse();
        response.setUserid(userMasterEntity.getUserid());
        response.setUserName(userMasterEntity.getUserName());
        response.setZoneId(userMasterEntity.getZoneCode());
        response.setRole(userMasterEntity.getRole().getRoleName());
        response.setDistribution(distribution);
        response.setProductId(productId);
        return response;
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
                .orElseThrow(() -> new RewardException("Product not found: " + request.getProductId()));
        
        ZoneReward newZoneReward = new ZoneReward();
        newZoneReward.setZoneId(request.getZoneId());
        newZoneReward.setHierarchyId(request.getHierarchyId());
        newZoneReward.setTxnType(request.getTxnType());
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

    private void validateInput(Integer zoneId, Integer hierarchyLevel,
                              Long productId, Double tranAmount) {
        if (zoneId == null || zoneId < 1) throw new RewardException("Invalid zone ID: " + zoneId);
        if (hierarchyLevel == null || hierarchyLevel < 1 || hierarchyLevel > 3) 
            throw new RewardException("Invalid hierarchy level: " + hierarchyLevel);
        if (productId == null || !productRepo.existsById(productId)) 
            throw new RewardException("Invalid product ID: " + productId);
        if (tranAmount == null || tranAmount <= 0) throw new RewardException("Invalid amount: " + tranAmount);
    }

    private void validateProductConsistency(Long configuredProductId, Long requestedProductId) {
        if (!configuredProductId.equals(requestedProductId)) {
            throw new RewardException("Product mismatch. Configured: " + configuredProductId 
                                    + ", Requested: " + requestedProductId);
        }
    }

    private void validatePercentageSum(List<HierarchyReward> hierarchyRewards) {
        double total = hierarchyRewards.stream()
            .mapToDouble(HierarchyReward::getRewardPercentage)
            .sum();
        if (Math.abs(total - 100.0) > 0.001) {
            throw new RewardException("Invalid hierarchy percentages. Total: " + total);
        }
    }

    private Map<String, Double> calculateDistribution(Double baseAmount,
                                                     List<HierarchyReward> hierarchyRewards) {
        Map<String, Double> distribution = new LinkedHashMap<>();
        for (HierarchyReward hr : hierarchyRewards) {
            double reward = baseAmount * (hr.getRewardPercentage() / 100);
            distribution.put(hr.getRole().getRoleName(), Math.round(reward * 100.0) / 100.0);
        }
        return distribution;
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

    public ZoneReward createZoneReward(ZoneRewardRequest request) {
        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RewardException("Product not found: " + request.getProductId()));
            
        List<TxnRange> txnRanges = txnRangeRepo.findByTxnRangeId(request.getTxnRangeId());
        if (txnRanges.isEmpty()) {
            throw new RewardException("Transaction range group not found: " + request.getTxnRangeId());
        }

        ZoneRewardId compositeKey = new ZoneRewardId(
            request.getZoneId(), 
            request.getHierarchyId(), 
            request.getProductId()
        );
        
        if (zoneRewardRepo.existsById(compositeKey)) {
            throw new RewardException("Zone reward already exists");
        }

        ZoneReward zr = new ZoneReward();
        zr.setZoneId(request.getZoneId());
        zr.setHierarchyId(request.getHierarchyId());
        zr.setProduct(product);
        zr.setProductId(product.getProductId());
        zr.setTxnRangeId(request.getTxnRangeId());
        return zoneRewardRepo.save(zr);
    }
   
    public RewardTransactionResponse createRewardTransaction(RewardTransactionRequest request) {
        if (request.getTransactionId() == null || request.getTransactionId().isEmpty()) {
            throw new RewardException("Transaction ID is required");
        }
        
        // Validate transactionId is numeric
        if (!request.getTransactionId().matches("\\d+")) {
            throw new RewardException("Invalid transactionId: Must be numeric");
        }
        Long transactionIdLong = Long.parseLong(request.getTransactionId());

        if (rewardTransactionRepo.existsByTransactionId(transactionIdLong)) {
            return new RewardTransactionResponse(false, "Transaction Already Exists");
        }

        UserMasterEntity userMasterEntity = userRepo.findById(request.getUserid())
            .orElseThrow(() -> new RewardException("User not found: " + request.getUserid()));

        ZoneReward zoneReward = zoneRewardRepo.findByZoneCode(userMasterEntity.getZoneCode())
            .orElseThrow(() -> new RewardException("Zone reward config not found"));

        if (!zoneReward.getProductId().equals(request.getProductId())) {
            throw new RewardException("Product ID does not match zone reward configuration");
        }

        RewardResponse rewardResponse = calculateReward(
            request.getUserid(),
            userMasterEntity.getZoneCode(),
            zoneReward.getHierarchyId(),
            request.getProductId(),
            request.getTranAmount()
        );

        double totalReward = rewardResponse.getDistribution().values().stream()
            .mapToDouble(Double::doubleValue)
            .sum();

        RewardTransaction rewardTransaction = new RewardTransaction();
        rewardTransaction.setUserMasterEntity(userMasterEntity);
        rewardTransaction.setProduct(productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RewardException("Product not found")));
        rewardTransaction.setTransactionId(transactionIdLong); // Use Long in DB
        rewardTransaction.setTranAmount(request.getTranAmount());
        rewardTransaction.setTotalReward(totalReward);
        rewardTransaction.setDistributionJson(convertToJson(rewardResponse.getDistribution()));
        rewardTransaction.setZoneId(userMasterEntity.getZoneCode());
        rewardTransaction.setHierarchyId(zoneReward.getHierarchyId());
        rewardTransaction.setRewardAmount(totalReward);
        rewardTransactionRepo.save(rewardTransaction);

        return new RewardTransactionResponse(
            true,
            totalReward,
            rewardResponse.getDistribution(),
            rewardTransaction.getRewardTranId(),
            request.getTransactionId() // Return original String ID
        );
    }

    private String convertToJson(Map<String, Double> distribution) {
        try {
            return new ObjectMapper().writeValueAsString(distribution);
        } catch (JsonProcessingException e) {
            throw new RewardException("JSON conversion failed: " + e.getMessage());
        }
    }
    
    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepo.findAll();
        return products.stream()
                .map(p -> new ProductResponse(p.getProductId(), p.getProductName()))
                .collect(Collectors.toList());
    }
    
    public List<GetTxnRangeResponse> getAllTxnRanges() {
        List<TxnRange> txnRanges = txnRangeRepo.findAll();
        return txnRanges.stream()
                .map(txn -> new GetTxnRangeResponse(
                        txn.getId(),
                        txn.getTxnRangeId(),
                        txn.getMinAmt(),
                        txn.getMaxAmt(),
                        txn.getRewardAmt()))
                .collect(Collectors.toList());
    }

    public static class RewardException extends RuntimeException {
        public RewardException(String message) { super(message); }
    }
}