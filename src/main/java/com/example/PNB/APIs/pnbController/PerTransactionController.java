package com.example.PNB.APIs.pnbController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.PNB.APIs.dto.*;
import com.example.PNB.APIs.PNBEntity.Product;
import com.example.PNB.APIs.PNBEntity.TxnRange;
import com.example.PNB.APIs.PNBEntity.ZoneReward;
import com.example.PNB.APIs.PNBEntity.ZoneRewardId;
import com.example.PNB.APIs.PNBRepository.ProductRepository;
import com.example.PNB.APIs.PNBRepository.TxnRangeRepository;
import com.example.PNB.APIs.PNBRepository.ZoneRewardRepository;
import com.example.PNB.APIs.pnbServices.CumulativeRewardService.RewardException;
import com.example.PNB.APIs.dto.ConfigZoneRewardRequest;
import com.example.PNB.APIs.dto.ConfigZoneRewardResponse;
import com.example.PNB.APIs.dto.RewardTransactionRequest;
import com.example.PNB.APIs.dto.RewardTransactionResponse;
import com.example.PNB.APIs.dto.TxnRangeRequest;
import com.example.PNB.APIs.dto.TxnRangeResponse;
import com.example.PNB.APIs.dto.ZoneRewardRequest;
import com.example.PNB.APIs.pnbServices.PerTransactionRewardService;
import java.util.List;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/rewards/per-transaction")
public class PerTransactionController {

    private final PerTransactionRewardService rewardService;
    private final TxnRangeRepository txnRangeRepo;
    private final ZoneRewardRepository zoneRewardRepo;
    private final ProductRepository productRepo;

    public PerTransactionController(PerTransactionRewardService rewardService,
                                   TxnRangeRepository txnRangeRepo,
                                   ZoneRewardRepository zoneRewardRepo,
                                   ProductRepository productRepo) {
        this.rewardService = rewardService;
        this.txnRangeRepo = txnRangeRepo;
        this.zoneRewardRepo = zoneRewardRepo;
        this.productRepo = productRepo;
    }

    // Existing endpoints
    @PostMapping("/calculate")
    public ResponseEntity<?> calculateReward(
            @RequestParam Long userid,
            @RequestParam Integer zoneId,
            @RequestParam Integer hierarchyLevel,
            @RequestParam Long productId,
            @RequestParam Double tranAmount) {
        try {
            return ResponseEntity.ok(rewardService.calculateReward(
                    userid, zoneId, hierarchyLevel, productId, tranAmount));
        } catch (PerTransactionRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // New configuration endpoint
    @PostMapping("/config-zone-rewards")
    public ResponseEntity<ConfigZoneRewardResponse> updateConfigZoneReward(
            @RequestBody ConfigZoneRewardRequest request) {
        rewardService.updateConfigZoneReward(request);
        return ResponseEntity.ok().body(
            new ConfigZoneRewardResponse(
                "Configuration updated successfully",
                200,
                request
            )
        );
    }

    @PostMapping("/reward-transactions")
    public ResponseEntity<?> createRewardTransaction(@Valid @RequestBody RewardTransactionRequest request) {
        try {
            RewardTransactionResponse response = rewardService.createRewardTransaction(request);
            return ResponseEntity.ok(response);
        } catch (PerTransactionRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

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
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(rewardService.createTxnRange(request));
        } catch (PerTransactionRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/txn-ranges/{id}")
    public ResponseEntity<TxnRangeResponse> updateTxnRange(@PathVariable Long id, 
                                                          @RequestBody TxnRangeRequest request) {
        try {
            return ResponseEntity.ok(rewardService.updateTxnRangeAndZoneReward(id, request));
        } catch (PerTransactionRewardService.RewardException e) {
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

    @GetMapping("/zone-rewards")
    public ResponseEntity<List<ZoneReward>> getAllZoneRewards() {
        return ResponseEntity.ok(zoneRewardRepo.findByTxnType(1));
    }

    @PostMapping("/zone-rewards")
    public ResponseEntity<ZoneReward> createZoneReward(@RequestBody ZoneRewardRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(rewardService.createZoneReward(request));
        } catch (PerTransactionRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @GetMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<ZoneReward> getZoneReward(
            @PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @PathVariable Long productId) {
        return zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(
                zoneId, hierarchyId, 1, productId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<Void> deleteZoneReward(
            @PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @PathVariable Long productId) {
        ZoneReward zr = zoneRewardRepo
            .findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyId, 1, productId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        zoneRewardRepo.delete(zr);
        return ResponseEntity.noContent().build();
    }
}