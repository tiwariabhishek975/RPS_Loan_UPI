package com.example.PNB.APIs.pnbController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.PNB.APIs.dto.*;
import com.example.PNB.APIs.PNBEntity.*;
import com.example.PNB.APIs.PNBRepository.*;
import com.example.PNB.APIs.pnbServices.*;
import java.util.List;

@RestController
@RequestMapping("/api/rewards/cumulative")
public class CumulativeController {
    
    private final CumulativeRewardService rewardService;
    private final ZoneRewardRepository zoneRewardRepo;
    private final ProductRepository productRepo;

    public CumulativeController(CumulativeRewardService rewardService,
                               ZoneRewardRepository zoneRewardRepo,
                               ProductRepository productRepo) {
        this.rewardService = rewardService;
        this.zoneRewardRepo = zoneRewardRepo;
        this.productRepo = productRepo;
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculateReward(
            @RequestParam Long userId,
            @RequestParam Integer zoneId,
            @RequestParam Integer hierarchyLevel,
            @RequestParam Long productId,
            @RequestParam Integer txnCount) {
        try {
            return ResponseEntity.ok(rewardService.calculateReward(
                userId, zoneId, hierarchyLevel, productId, txnCount));
        } catch (CumulativeRewardService.RewardException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/zone-rewards")
    public ResponseEntity<List<ZoneReward>> getAllZoneRewards() {
        return ResponseEntity.ok(zoneRewardRepo.findByTxnType(0));
    }

    @PostMapping("/zone-rewards")
    public ResponseEntity<ZoneReward> createZoneReward(@RequestBody ZoneRewardRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(rewardService.createZoneReward(request));
        } catch (CumulativeRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @GetMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<ZoneReward> getZoneReward(
    		@PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @PathVariable  Long productId) {
        return zoneRewardRepo.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyId, 0, productId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<ZoneReward> updateZoneReward(
    		@PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @PathVariable  Long productId,
            @RequestBody ZoneRewardRequest request) {
        try {
            ZoneReward existing = zoneRewardRepo
            		.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyId, 0, productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

            //existing.setRewardPerTransaction(request.getRewardPerTransaction());
            return ResponseEntity.ok(zoneRewardRepo.save(existing));
        } catch (CumulativeRewardService.RewardException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/zone-rewards/{zoneId}/{hierarchyId}")
    public ResponseEntity<Void> deleteZoneReward(
    		@PathVariable Integer zoneId,
            @PathVariable Integer hierarchyId,
            @PathVariable  Long productId) {
        ZoneReward zr = zoneRewardRepo
        		.findByZoneIdAndHierarchyIdAndTxnTypeAndProduct_ProductId(zoneId, hierarchyId, 0, productId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        
        zoneRewardRepo.delete(zr);
        return ResponseEntity.noContent().build();
    }
}