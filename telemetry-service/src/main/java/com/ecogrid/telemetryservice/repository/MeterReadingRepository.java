package com.ecogrid.telemetryservice.repository;

import com.ecogrid.telemetryservice.model.MeterReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MeterReadingRepository extends JpaRepository<MeterReading, Long> {
    List<MeterReading> findByProsumerId(Long prosumerId);
}