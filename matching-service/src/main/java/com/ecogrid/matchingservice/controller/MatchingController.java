package com.ecogrid.matchingservice.controller;

import com.ecogrid.matchingservice.model.EnergyOrder;
import com.ecogrid.matchingservice.repository.EnergyOrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {

    private final EnergyOrderRepository energyOrderRepository;

    public MatchingController(EnergyOrderRepository energyOrderRepository) {
        this.energyOrderRepository = energyOrderRepository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<EnergyOrder> createMatch(@RequestBody EnergyOrder order) {
        return ResponseEntity.ok(energyOrderRepository.save(order));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<EnergyOrder>> getAllMatches() {
        return ResponseEntity.ok(energyOrderRepository.findAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<EnergyOrder> getMatchById(@PathVariable Long id) {
        return energyOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<EnergyOrder> updateMatch(@PathVariable Long id, @RequestBody EnergyOrder details) {
        return energyOrderRepository.findById(id).map(order -> {
            order.setProducerId(details.getProducerId());
            order.setConsumerId(details.getConsumerId());
            order.setEnergyUnitsKwh(details.getEnergyUnitsKwh());
            order.setRatePerKwh(details.getRatePerKwh());
            order.setStatus(details.getStatus());
            return ResponseEntity.ok(energyOrderRepository.save(order));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatch(@PathVariable Long id) {
        if (energyOrderRepository.existsById(id)) {
            energyOrderRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}