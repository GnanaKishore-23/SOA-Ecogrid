package com.ecogrid.prosumerservice.controller;

import com.ecogrid.prosumerservice.model.ProsumerProfile;
import com.ecogrid.prosumerservice.repository.ProsumerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prosumers")
public class ProsumerController {

    private final ProsumerRepository prosumerRepository;

    public ProsumerController(ProsumerRepository prosumerRepository) {
        this.prosumerRepository = prosumerRepository;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ProsumerProfile> createProsumer(@RequestBody ProsumerProfile prosumer) {
        return ResponseEntity.ok(prosumerRepository.save(prosumer));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<ProsumerProfile>> getAllProsumers() {
        return ResponseEntity.ok(prosumerRepository.findAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ProsumerProfile> getProsumerById(@PathVariable Long id) {
        return prosumerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE (Fixes the 405 Method Not Allowed error)
    @PutMapping("/{id}")
    public ResponseEntity<ProsumerProfile> updateProsumer(@PathVariable Long id, @RequestBody ProsumerProfile details) {
        return prosumerRepository.findById(id).map(prosumer -> {
            prosumer.setName(details.getName());
            prosumer.setEnergyType(details.getEnergyType());
            prosumer.setSurplusCapacityKw(details.getSurplusCapacityKw());
            prosumer.setLocationGridZone(details.getLocationGridZone());
            return ResponseEntity.ok(prosumerRepository.save(prosumer));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProsumer(@PathVariable Long id) {
        if (prosumerRepository.existsById(id)) {
            prosumerRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}