package com.ecogrid.settlementservice.repository;

import com.ecogrid.settlementservice.model.SettlementRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SettlementRepository extends JpaRepository<SettlementRecord, Long> {
}