package com.ecogrid.telemetryservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "telemetry_logs")
public class MeterReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long prosumerId;
    private Double generatedKwh;
    private Double consumedKwh;
    private LocalDateTime timestamp;

    @PrePersist
    public void onCreate() {
        this.timestamp = LocalDateTime.now();
    }

    public MeterReading() {}

    public MeterReading(Long prosumerId, Double generatedKwh, Double consumedKwh) {
        this.prosumerId = prosumerId;
        this.generatedKwh = generatedKwh;
        this.consumedKwh = consumedKwh;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProsumerId() { return prosumerId; }
    public void setProsumerId(Long prosumerId) { this.prosumerId = prosumerId; }

    public Double getGeneratedKwh() { return generatedKwh; }
    public void setGeneratedKwh(Double generatedKwh) { this.generatedKwh = generatedKwh; }

    public Double getConsumedKwh() { return consumedKwh; }
    public void setConsumedKwh(Double consumedKwh) { this.consumedKwh = consumedKwh; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}