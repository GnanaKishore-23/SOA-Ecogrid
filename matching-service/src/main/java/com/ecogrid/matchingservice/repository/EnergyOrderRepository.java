package com.ecogrid.matchingservice.repository;

import com.ecogrid.matchingservice.model.EnergyOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnergyOrderRepository extends JpaRepository<EnergyOrder, Long> {
}