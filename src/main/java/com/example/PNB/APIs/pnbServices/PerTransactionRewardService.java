package com.example.PNB.APIs.pnbServices;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.example.PNB.APIs.dto.*;
import com.example.PNB.APIs.dto.RewardResponse;
import com.example.PNB.APIs.dto.RewardTransactionRequest;
import com.example.PNB.APIs.dto.RewardTransactionResponse;
import com.example.PNB.APIs.dto.TxnRangeRequest;
import com.example.PNB.APIs.dto.TxnRangeResponse;
import com.example.PNB.APIs.dto.ZoneRewardRequest;
import com.example.PNB.APIs.pnbServices.PerTransactionRewardService.RewardException;
import com.example.PNB.APIs.PNBEntity.HierarchyReward;
import com.example.PNB.APIs.PNBEntity.Product;
import com.example.PNB.APIs.PNBEntity.RewardTransaction;
import com.example.PNB.APIs.PNBEntity.Transaction;
import com.example.PNB.APIs.PNBEntity.TxnRange;
import com.example.PNB.APIs.PNBEntity.UserMasterEntity;
import com.example.PNB.APIs.PNBEntity.ZoneReward;
import com.example.PNB.APIs.PNBEntity.ZoneRewardId;
import com.example.PNB.APIs.PNBRepository.HierarchyRewardRepository;
import com.example.PNB.APIs.PNBRepository.ProductRepository;
import com.example.PNB.APIs.PNBRepository.RewardTransactionRepository;
import com.example.PNB.APIs.PNBRepository.TransactionRepository;
import com.example.PNB.APIs.PNBRepository.TxnRangeRepository;
import com.example.PNB.APIs.PNBRepository.UserRepository;
import com.example.PNB.APIs.PNBRepository.ZoneRewardRepository;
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
    
    public PerTransactionRewardService(TxnRangeRepository txnRangeRepo,
                                      ZoneRewardRepository zoneRewardRepo,
                                      HierarchyRewardRepository hierarchyRepo,
                                      ProductRepository productRepo,
                                      UserRepository userRepo,
                                      RewardTransactionRepository rewardTransactionRepo,
                                      TransactionRepository transactionRepo) {
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.hierarchyRepo = hierarchyRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.rewardTransactionRepo = rewardTransactionRepo;
        this.transactionRepo = transactionRepo;
    }

    // Existing method - unchanged
    //private Double tranAmount;
    public RewardResponse calculateReward(Long userid, Integer zoneId, Integer hierarchyLevel,
            Long productId, Double tranAmount) {
    	UserMasterEntity userMasterEntity = userRepo.findById(userid)
                .orElseThrow(() -> new RewardException("User not found: " + userid));
        if (!userMasterEntity.getZoneId().equals(zoneId)) {
            throw new RewardException("User zone mismatch. User belongs to zone: " + userMasterEntity.getZoneId());
        }
        validateInput(zoneId, hierarchyLevel, productId, tranAmount);

        List<TxnRange> txnRanges = txnRangeRepo.findByMinAmtLessThanEqualAndMaxAmtGreaterThanEqual(tranAmount, tranAmount);
        if (txnRanges.isEmpty()) {
            throw new RewardException("No matching range found for amount: " + tranAmount);
        } else if (txnRanges.size() > 1) {
            throw new RewardException("Multiple ranges found for amount: " + tranAmount + ". Ensure ranges are non-overlapping.");
        }
        TxnRange txnRange = txnRanges.get(0);
        ZoneReward zoneReward = zoneRewardRepo
                .findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyLevel, 1, productId)
                .orElseThrow(() -> new RewardException("Zone config not found for zone: " + zoneId));

        validateProductConsistency(zoneReward.getProduct().getProductId(), productId);

        List<HierarchyReward> hierarchyRewards = hierarchyRepo.findByHierarchyLevel(hierarchyLevel);
        validatePercentageSum(hierarchyRewards);
        Map<String, Double> distribution = calculateDistribution(txnRange.getRewardAmt(), hierarchyRewards);
        
        RewardResponse response = new RewardResponse();
        response.setUserid(userMasterEntity.getUserid());
        response.setUserName(userMasterEntity.getUserName());
        response.setZoneId(userMasterEntity.getZoneId());
        response.setRole(userMasterEntity.getRole().getRoleName());
        response.setDistribution(distribution);
        response.setProductId(productId);
        return response;
    }

    // New transactional method for updates
    public TxnRangeResponse updateTxnRangeAndZoneReward(Long id, TxnRangeRequest request) {
        TxnRange existingTxnRange = txnRangeRepo.findById(id)
                .orElseThrow(() -> new RewardException("TxnRange not found"));

        // Update TxnRange
        existingTxnRange.setMinAmt(request.getMinAmt());
        existingTxnRange.setMaxAmt(request.getMaxAmt());
        existingTxnRange.setRewardAmt(request.getRewardAmt());
        TxnRange updatedTxnRange = txnRangeRepo.save(existingTxnRange);

        // Handle ZoneReward update
        updateZoneReward(id, request, updatedTxnRange);

        return buildResponse(updatedTxnRange, request);
    }

    private void updateZoneReward(Long id, TxnRangeRequest request, TxnRange txnRange) {
        // Delete existing
        zoneRewardRepo.deleteByTxnRangeId(id);
        
        // Create new
        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RewardException("Product not found"));
        
        ZoneReward newZoneReward = new ZoneReward();
        newZoneReward.setZoneId(request.getZoneId());
        newZoneReward.setHierarchyId(request.getHierarchyId());
        newZoneReward.setTxnType(1);
        newZoneReward.setProduct(product);
        newZoneReward.setTxnRange(txnRange);
        zoneRewardRepo.save(newZoneReward);
    }

    private TxnRangeResponse buildResponse(TxnRange txnRange, TxnRangeRequest request) {
        TxnRangeResponse response = new TxnRangeResponse();
        response.setTxnRangeId(txnRange.getTxnRangeId());
        response.setMinAmt(txnRange.getMinAmt());
        response.setMaxAmt(txnRange.getMaxAmt());
        response.setRewardAmt(txnRange.getRewardAmt());
        response.setTxnCount(txnRange.getTxnCount());
        response.setProductId(request.getProductId());
        response.setZoneId(request.getZoneId());
        response.setHierarchyId(request.getHierarchyId());
        return response;
    }

    // Existing methods below - all unchanged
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
            
        TxnRange txnRange = txnRangeRepo.findById(request.getTxnRangeId())
                .orElseThrow(() -> new RewardException("Transaction range not found: " + request.getTxnRangeId()));

        if (zoneRewardRepo.existsById(new ZoneRewardId(
            request.getZoneId(), request.getHierarchyId(), 1))) {
            throw new RewardException("Zone reward already exists");
        }

        ZoneReward zr = new ZoneReward();
        zr.setZoneId(request.getZoneId());
        zr.setHierarchyId(request.getHierarchyId());
        zr.setTxnType(1);
        zr.setProduct(product);
        zr.setTxnRange(txnRange);
        
        return zoneRewardRepo.save(zr);
    }
    
    public RewardTransactionResponse createRewardTransaction(RewardTransactionRequest request) {
        if (request.getTransactionId() == null) throw new RewardException("Transaction ID is required");
        if (rewardTransactionRepo.existsByTransaction_TransactionId(request.getTransactionId())) {
            return new RewardTransactionResponse(false, "Transaction Already Exist");
        }
        Transaction transaction = transactionRepo.findByTransactionId(request.getTransactionId())
            .orElseThrow(() -> new RewardException("Transaction not found: " + request.getTransactionId()));
        if (!transaction.getProductId().equals(request.getProductId())) {
            throw new RewardException("Product ID mismatch");
        }
        if (!transaction.getTranAmount().equals(request.getTranAmount())) {
            throw new RewardException("Amount mismatch");
        }
        UserMasterEntity userMasterEntity = userRepo.findById(request.getUserid())
            .orElseThrow(() -> new RewardException("User not found: " + request.getUserid()));
        if (!userMasterEntity.getZoneId().equals(transaction.getZoneId().intValue())) {
            throw new RewardException("Zone mismatch");
        }
        RewardResponse rewardResponse = calculateReward(
            request.getUserid(),
            transaction.getZoneId().intValue(),
            transaction.getHierarchyId().intValue(),
            transaction.getProductId(),
            transaction.getTranAmount()
        );
        double totalReward = rewardResponse.getDistribution().values().stream()
            .mapToDouble(Double::doubleValue)
            .sum();
        RewardTransaction rewardTransaction = new RewardTransaction();
        rewardTransaction.setUserMasterEntity(userMasterEntity);
        rewardTransaction.setProduct(productRepo.findById(transaction.getProductId()).orElseThrow());
        rewardTransaction.setTransaction(transaction);
        rewardTransaction.setTranAmount(transaction.getTranAmount());
        rewardTransaction.setTotalReward(totalReward);
        rewardTransaction.setDistributionJson(convertToJson(rewardResponse.getDistribution()));
        rewardTransactionRepo.save(rewardTransaction);
        RewardTransactionResponse response = new RewardTransactionResponse();
        response.setRewardStatus(true);
        response.setTotalRewardAmount(totalReward);
        response.setDistribution(rewardResponse.getDistribution());
        response.setRewardTxnId(rewardTransaction.getRewardTranId());
        response.setTransactionId(transaction.getTransactionId());
        return response;
    }

    private String convertToJson(Map<String, Double> distribution) {
        try {
            return new ObjectMapper().writeValueAsString(distribution);
        } catch (JsonProcessingException e) {
            throw new RewardException("JSON conversion failed: " + e.getMessage());
        }
    }

    public static class RewardException extends RuntimeException {
        public RewardException(String message) { super(message); }
    }
}