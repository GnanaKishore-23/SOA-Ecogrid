package com.ecogrid.telemetryservice.controller;

import com.ecogrid.telemetryservice.model.MeterReading;
import com.ecogrid.telemetryservice.repository.MeterReadingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class TelemetryController {

    private final MeterReadingRepository repository;

    public TelemetryController(MeterReadingRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<MeterReading> logTelemetry(@RequestBody MeterReading reading) {
        MeterReading saved = repository.save(reading);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<MeterReading> getAllReadings() {
        return repository.findAll();
    }

    @GetMapping("/prosumer/{prosumerId}")
    public List<MeterReading> getTelemetryByProsumer(@PathVariable Long prosumerId) {
        return repository.findByProsumerId(prosumerId);
    }
}