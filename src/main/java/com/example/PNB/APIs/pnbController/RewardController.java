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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

//import net.bytebuddy.asm.Advice.OffsetMapping.Sort;

import java.util.List;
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

    public RewardController(
        PerTransactionRewardService perTransactionService,
        CumulativeRewardService cumulativeService,
        TxnRangeRepository txnRangeRepo,
        ZoneRewardRepository zoneRewardRepo,
        ProductRepository productRepo,
        RewardTransactionRepository rewardTransactionRepo) {

        this.perTransactionService = perTransactionService;
        this.cumulativeService = cumulativeService;
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.productRepo = productRepo;
        this.rewardTransactionRepo = rewardTransactionRepo;
    }
    
    
    // ==================== PAGINATED TRANSACTIONS API ====================
 // Fixed API method
    @GetMapping("/reward-transactions/list")
    public ResponseEntity<Page<RewardTransaction>> getRewardTransactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "rewardTranId,desc") String sort) {

        Sort.Direction direction = sort.endsWith(",desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        String sortBy = sort.split(",")[0];
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        // Use pageable in findAll()
        return ResponseEntity.ok(rewardTransactionRepo.findAll(pageable)); 
    }
    
    
    @GetMapping("/zone-configurations")
    public ResponseEntity<List<ZoneReward>> getAllZoneConfigurations() {
        return ResponseEntity.ok(zoneRewardRepo.findAll());
    }

    // Calculate Reward
    @PostMapping("/calculate")
    public ResponseEntity<?> calculateReward(
            @RequestParam Integer txnType,
            @RequestParam Long userid,
            @RequestParam Integer zoneId,
            @RequestParam Integer hierarchyLevel,
            @RequestParam Long productId,
            @RequestParam(required = false) Double tranAmount,
            @RequestParam(required = false) Integer txnCount) {

        try {
            if (txnType == 1) {
                if (tranAmount == null) throw new IllegalArgumentException("tranAmount required for txn_type=1");
                return ResponseEntity.ok(perTransactionService.calculateReward(
                    userid, zoneId, hierarchyLevel, productId, tranAmount));
            } else if (txnType == 0) {
                if (txnCount == null) throw new IllegalArgumentException("txnCount required for txn_type=0");
                return ResponseEntity.ok(cumulativeService.calculateReward(
                    userid, zoneId, hierarchyLevel, productId, txnCount));
            } else {
                throw new IllegalArgumentException("Invalid txn_type");
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Config Zone Rewards
    @PostMapping("/config-zone-rewards")
    public ResponseEntity<ConfigZoneRewardResponse> updateConfigZoneReward(
            @RequestParam Integer txnType,
            @RequestBody ConfigZoneRewardRequest request) {

        if (txnType == 1) {
            perTransactionService.updateConfigZoneReward(request);
        } else if (txnType == 0) {
            cumulativeService.updateConfigZoneReward(request);
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid txn_type");
        }
        return ResponseEntity.ok(new ConfigZoneRewardResponse("Configuration updated", 200, request));
    }

    // Reward Transactions
    @PostMapping("/reward-transactions")
public ResponseEntity<?> createRewardTransaction(
        @RequestParam Integer txnType,
        @Valid @RequestBody RewardTransactionRequest request) {

    // Validate transactionId format
    if (!request.getTransactionId().matches("\\d+")) {
        return ResponseEntity.badRequest().body("Invalid transactionId: Must be numeric");
    }

    try {
        if (txnType == 1) {
            RewardTransactionResponse response = perTransactionService.createRewardTransaction(request);
            return ResponseEntity.ok(response);
        } else {
            throw new UnsupportedOperationException("Cumulative reward transactions not supported");
        }
    } catch (PerTransactionRewardService.RewardException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

    // Txn Ranges - CRUD
    @GetMapping("/txn-ranges")
    public ResponseEntity<List<TxnRange>> getAllTxnRanges(@RequestParam Integer txnType) {
        return ResponseEntity.ok(txnRangeRepo.findAll());
    }

    @GetMapping("/txn-ranges/{id}")
    public ResponseEntity<TxnRange> getTxnRangeById(@PathVariable Long id, @RequestParam Integer txnType) {
        return txnRangeRepo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/txn-ranges")
    public ResponseEntity<TxnRange> createTxnRange(
            @RequestParam Integer txnType,
            @RequestBody TxnRangeRequest request) {

        try {
            if (txnType == 1) {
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
            @RequestParam Integer txnType,
            @RequestBody TxnRangeRequest request) {

        try {
            if (txnType == 1) {
                return ResponseEntity.ok(perTransactionService.updateTxnRangeAndZoneReward(id, request));
            } else {
                return ResponseEntity.ok(cumulativeService.updateTxnRangeAndZoneReward(id, request));
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/txn-ranges/{id}")
    public ResponseEntity<Void> deleteTxnRange(
            @PathVariable Long id,
            @RequestParam Integer txnType) {

        TxnRange range = txnRangeRepo.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        txnRangeRepo.delete(range);
        return ResponseEntity.noContent().build();
    }

    // Zone Rewards - CRUD
    @GetMapping("/zone-rewards")
    public ResponseEntity<List<ZoneReward>> getAllZoneRewards(@RequestParam Integer txnType) {
        return ResponseEntity.ok(zoneRewardRepo.findByTxnType(txnType));
    }

    @PostMapping("/zone-rewards")
    public ResponseEntity<ZoneReward> createZoneReward(
            @RequestParam Integer txnType,
            @RequestBody ZoneRewardRequest request) {

        try {
            if (txnType == 1) {
                return ResponseEntity.status(HttpStatus.CREATED)
                    .body(perTransactionService.createZoneReward(request));
            } else {
                return ResponseEntity.status(HttpStatus.CREATED)
                    .body(cumulativeService.createZoneReward(request));
            }
        } catch (PerTransactionRewardService.RewardException | CumulativeRewardService.RewardException e) {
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
}