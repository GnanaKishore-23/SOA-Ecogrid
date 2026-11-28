package com.ecogrid.settlementservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "settlements")
public class SettlementRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long matchId;
    private Long producerId;
    private Long consumerId;
    private Double amountInr;
    private String paymentStatus;

    public SettlementRecord() {
    }

    public SettlementRecord(Long matchId, Long producerId, Long consumerId, Double amountInr, String paymentStatus) {
        this.matchId = matchId;
        this.producerId = producerId;
        this.consumerId = consumerId;
        this.amountInr = amountInr;
        this.paymentStatus = paymentStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMatchId() {
        return matchId;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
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

    public Double getAmountInr() {
        return amountInr;
    }

    public void setAmountInr(Double amountInr) {
        this.amountInr = amountInr;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}