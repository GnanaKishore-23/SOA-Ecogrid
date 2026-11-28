package com.ecogrid.matchingservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "energy_orders")
public class EnergyOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long producerId;
    private Long consumerId;
    private Double energyUnitsKwh;
    private Double ratePerKwh;
    private String status;

    public EnergyOrder() {
    }

    public EnergyOrder(Long producerId, Long consumerId, Double energyUnitsKwh, Double ratePerKwh, String status) {
        this.producerId = producerId;
        this.consumerId = consumerId;
        this.energyUnitsKwh = energyUnitsKwh;
        this.ratePerKwh = ratePerKwh;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProducerId() {
        return producerId;
    }

    public void setProducerId(Long producerId) {
        this.producerId = producerId;
    }

    public Long getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(Long consumerId) {
        this.consumerId = consumerId;
    }

    public Double getEnergyUnitsKwh() {
        return energyUnitsKwh;
    }

    public void setEnergyUnitsKwh(Double energyUnitsKwh) {
        this.energyUnitsKwh = energyUnitsKwh;
    }

    public Double getRatePerKwh() {
        return ratePerKwh;
    }

    public void setRatePerKwh(Double ratePerKwh) {
        this.ratePerKwh = ratePerKwh;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}