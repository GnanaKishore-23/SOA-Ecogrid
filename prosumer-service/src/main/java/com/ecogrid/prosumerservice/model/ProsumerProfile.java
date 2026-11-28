package com.ecogrid.prosumerservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "prosumers")
public class ProsumerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String energyType;
    private Double surplusCapacityKw;
    private String locationGridZone;

    public ProsumerProfile() {}

    public ProsumerProfile(Long id, String name, String energyType, Double surplusCapacityKw, String locationGridZone) {
        this.id = id;
        this.name = name;
        this.energyType = energyType;
        this.surplusCapacityKw = surplusCapacityKw;
        this.locationGridZone = locationGridZone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEnergyType() { return energyType; }
    public void setEnergyType(String energyType) { this.energyType = energyType; }

    public Double getSurplusCapacityKw() { return surplusCapacityKw; }
    public void setSurplusCapacityKw(Double surplusCapacityKw) { this.surplusCapacityKw = surplusCapacityKw; }

    public String getLocationGridZone() { return locationGridZone; }
    public void setLocationGridZone(String locationGridZone) { this.locationGridZone = locationGridZone; }
}