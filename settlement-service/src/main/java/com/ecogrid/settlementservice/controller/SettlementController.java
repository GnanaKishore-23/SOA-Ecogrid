package com.ecogrid.settlementservice.controller;

import com.ecogrid.settlementservice.model.SettlementRecord;
import com.ecogrid.settlementservice.repository.SettlementRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/settlement")
public class SettlementController {

    private final SettlementRepository settlementRepository;

    public SettlementController(SettlementRepository settlementRepository) {
        this.settlementRepository = settlementRepository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<SettlementRecord> createSettlement(@RequestBody SettlementRecord settlement) {
        return ResponseEntity.ok(settlementRepository.save(settlement));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<SettlementRecord>> getAllSettlements() {
        return ResponseEntity.ok(settlementRepository.findAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<SettlementRecord> getSettlementById(@PathVariable Long id) {
        return settlementRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<SettlementRecord> updateSettlement(@PathVariable Long id, @RequestBody SettlementRecord details) {
        return settlementRepository.findById(id).map(settlement -> {
            settlement.setMatchId(details.getMatchId());
            settlement.setProducerId(details.getProducerId());
            settlement.setConsumerId(details.getConsumerId());
            settlement.setAmountInr(details.getAmountInr());
            settlement.setPaymentStatus(details.getPaymentStatus());
            return ResponseEntity.ok(settlementRepository.save(settlement));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSettlement(@PathVariable Long id) {
        if (settlementRepository.existsById(id)) {
            settlementRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}