 package com.example.PNB.APIs.pnbController;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.PNB.APIs.dto.*;
import com.example.PNB.APIs.PNBEntity.*;
import com.example.PNB.APIs.PNBRepository.*;
import com.example.PNB.APIs.pnbServices.*;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final PerTransactionRewardService perTransactionService;
    private final CumulativeRewardService cumulativeService;
    private final TxnRangeRepository txnRangeRepo;
    private final ZoneRewardRepository zoneRewardRepo;
    private final ProductRepository productRepo;
    private final RewardTransactionRepository rewardTransactionRepo;
    private final HierarchyRewardRepository hierarchyRewardRepo;

    public RewardController(
        PerTransactionRewardService perTransactionService,
        CumulativeRewardService cumulativeService,
        TxnRangeRepository txnRangeRepo,
        ZoneRewardRepository zoneRewardRepo,
        ProductRepository productRepo,
        RewardTransactionRepository rewardTransactionRepo,
        HierarchyRewardRepository hierarchyRewardRepo) {

        this.perTransactionService = perTransactionService;
        this.cumulativeService = cumulativeService;
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.productRepo = productRepo;
        this.rewardTransactionRepo = rewardTransactionRepo;
        this.hierarchyRewardRepo = hierarchyRewardRepo;
    }
    
    @GetMapping("/hierarchy-rewards")
    public ResponseEntity<List<HierarchyRewardDTO>> getAllHierarchyRewards() {
        List<HierarchyReward> hierarchies = hierarchyRewardRepo.findAll();
        List<HierarchyRewardDTO> response = hierarchies.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }
    
////////////////////////GET txn range list APIs//////////////////////
    
    
@GetMapping("/Get-txn-range-list")
public ResponseEntity<List<GetTxnRangeResponse>> getTxnRanges() {
return ResponseEntity.ok(perTransactionService.getAllTxnRanges());
}
    
    @GetMapping("/Get-Product-list")
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(perTransactionService.getAllProducts());
    }

    private HierarchyRewardDTO convertToDTO(HierarchyReward entity) {
        HierarchyRewardDTO dto = new HierarchyRewardDTO();
        dto.setHierarchyId(entity.gethId());        // Set PK as hierarchyId
        return dto;
    }
    
    // ==================== PAGINATED TRANSACTIONS API ====================
    @GetMapping("/reward-transactions/list")
    public ResponseEntity<Page<RewardTransaction>> getRewardTransactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "rewardTranId,desc") String sort) {

        Sort.Direction direction = sort.endsWith(",desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        String sortBy = sort.split(",")[0];
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return ResponseEntity.ok(rewardTransactionRepo.findAll(pageable)); 
    }
    //zone-configurations Modifications
    @GetMapping("/zone-configurations")
public ResponseEntity<List<ZoneRewardDTO>> getAllZoneConfigurations() {
    List<ZoneReward> zoneRewards = zoneRewardRepo.findAll();
    List<ZoneRewardDTO> dtos = zoneRewards.stream()
        .map(zoneReward -> {
            ZoneRewardDTO dto = new ZoneRewardDTO();
            dto.setZoneId(zoneReward.getZoneId());
            dto.setHierarchyId(zoneReward.getHierarchyId());
            dto.setTxnType(zoneReward.getTxnType());
            dto.setProductId(zoneReward.getProductId());
            dto.setTxnRangeId(zoneReward.getTxnRangeId());
            dto.setZoneCode(zoneReward.getZoneCode());
            
            // Fetch related HierarchyReward entries for this hierarchy level
            List<HierarchyReward> hierarchyRewards = hierarchyRewardRepo.findByHierarchyLevel(zoneReward.getHierarchyId());
            
            // Map to RoleReward DTOs
            List<RoleReward> roleRewards = hierarchyRewards.stream()
                .map(hr -> {
                    RoleReward rr = new RoleReward();
                    rr.setRoleName(hr.getRole().getRoleName());
                    rr.setRewardPercentage(hr.getRewardPercentage());
                    return rr;
                })
                .collect(Collectors.toList());
            dto.setRoleRewards(roleRewards);
            return dto;
        })
        .collect(Collectors.toList());
    return ResponseEntity.ok(dtos);
}

    // Calculate Reward
    @PostMapping("/calculate")
    public ResponseEntity<?> calculateReward(@Valid @RequestBody CalculateRewardRequest request) {
        try {
            if (request.getTxnType() == 1) {
                if (request.getTranAmount() == null) throw new IllegalArgumentException("tranAmount required for txn_type=1");
                return ResponseEntity.ok(perTransactionService.calculateReward(
                    request.getUserid(), request.getZoneId(), request.getHierarchyLevel(), request.getProductId(), request.getTranAmount()));
            } else if (request.getTxnType() == 0) {
                if (request.getTxnCount() == null) throw new IllegalArgumentException("txnCount required for txn_type=0");
                return ResponseEntity.ok(cumulativeService.calculateReward(
                    request.getUserid(), request.getZoneId(), request.getHierarchyLevel(), request.getProductId(), request.getTxnCount()));
            } else {
                throw new IllegalArgumentException("Invalid txn_type");
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Config Zone Rewards
 // Config Zone Rewards - Per Transaction
    @PostMapping("/config-zone-rewards")
    public ResponseEntity<ConfigZoneRewardResponse> updatePerTransactionConfigZoneReward(
            @RequestBody ConfigZoneRewardRequest request) {

        perTransactionService.updateConfigZoneReward(request);
        return ResponseEntity.ok(new ConfigZoneRewardResponse("Configuration updated", 200, request));
    }

    // Reward Transactions
    @PostMapping("/reward-transactions")
    public ResponseEntity<?> createRewardTransaction(@Valid @RequestBody RewardTransactionRequest request) {
        if (!request.getTransactionId().matches("\\d+")) {
            return ResponseEntity.badRequest().body("Invalid transactionId: Must be numeric");
        }

        try {
            RewardTransactionResponse response = perTransactionService.createRewardTransaction(request);
            return ResponseEntity.ok(response);
        } catch (PerTransactionRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    // Txn Ranges - CRUD
    @GetMapping("/txn-ranges")
    public ResponseEntity<List<TxnRange>> getAllTxnRanges() {
        return ResponseEntity.ok(txnRangeRepo.findAll());
    }

    @GetMapping("/txn-ranges/{id}")
    public ResponseEntity<TxnRange> getTxnRangeById(@PathVariable Long id) {
        return txnRangeRepo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/txn-ranges")
    public ResponseEntity<TxnRange> createTxnRange(@RequestBody TxnRangeRequest request) {
        try {
            if (request.getTxnType() == 1) {
                return ResponseEntity.status(HttpStatus.CREATED)
                    .body(perTransactionService.createTxnRange(request));
            } else {
                return ResponseEntity.status(HttpStatus.CREATED)
                    .body(cumulativeService.createTxnRange(request));
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/txn-ranges/{id}")
    public ResponseEntity<TxnRangeResponse> updateTxnRange(
            @PathVariable Long id,
            @RequestBody TxnRangeRequest request) {

        try {
            if (request.getTxnType() == 1) {
                return ResponseEntity.ok(perTransactionService.updateTxnRangeAndZoneReward(id, request));
            } else {
                return ResponseEntity.ok(cumulativeService.updateTxnRangeAndZoneReward(id, request));
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/txn-ranges/{id}")
    public ResponseEntity<Void> deleteTxnRange(@PathVariable Long id) {
        TxnRange range = txnRangeRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        txnRangeRepo.delete(range);
        return ResponseEntity.noContent().build();
    }

    // Zone Rewards - CRUD
    @GetMapping("/zone-rewards")
    public ResponseEntity<List<ZoneReward>> getAllZoneRewards() {
        return ResponseEntity.ok(zoneRewardRepo.findAll());
    }

    @PostMapping("/zone-rewards")
    public ResponseEntity<ZoneReward> createZoneReward(@RequestBody ZoneRewardRequest request) {
    	try {
    	    ZoneReward response = perTransactionService.createZoneReward(request);
    	    return ResponseEntity.ok(response);
    	} catch (PerTransactionRewardService.RewardException e) {
    		throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
    	}
    }


    
  
    @GetMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<ZoneReward> getZoneReward(
            @PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @RequestParam Long productId,
            @RequestParam Integer txnType) {

        return zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
                zoneId, hierarchyId, txnType, productId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<Void> deleteZoneReward(
            @PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @RequestParam Long productId,
            @RequestParam Integer txnType) {

        ZoneReward zr = zoneRewardRepo
            .findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyId, txnType, productId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        zoneRewardRepo.delete(zr);
        return ResponseEntity.noContent().build();
    }

 // Inner DTO for calculateReward
    public static class CalculateRewardRequest {
        private Integer txnType;
        private Long userid;
        private Integer zoneId;
        private Integer hierarchyLevel;
        private Long productId;
        private Double tranAmount;
        private Integer txnCount;

        // Getters and Setters
        public Integer getTxnType() { return txnType; }
        public void setTxnType(Integer txnType) { this.txnType = txnType; }
        public Long getUserid() { return userid; }
        public void setUserid(Long userid) { this.userid = userid; }
        public Integer getZoneId() { return zoneId; }
        public void setZoneId(Integer zoneId) { this.zoneId = zoneId; }
        public Integer getHierarchyLevel() { return hierarchyLevel; }
        public void setHierarchyLevel(Integer hierarchyLevel) { this.hierarchyLevel = hierarchyLevel; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Double getTranAmount() { return tranAmount; }
        public void setTranAmount(Double tranAmount) { this.tranAmount = tranAmount; }
        public Integer getTxnCount() { return txnCount; }
        public void setTxnCount(Integer txnCount) { this.txnCount = txnCount; }
    }
}