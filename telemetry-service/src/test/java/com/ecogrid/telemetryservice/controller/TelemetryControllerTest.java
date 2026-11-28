package com.ecogrid.telemetryservice.controller;

import com.ecogrid.telemetryservice.model.MeterReading;
import com.ecogrid.telemetryservice.repository.MeterReadingRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TelemetryController.class)
class TelemetryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MeterReadingRepository meterReadingRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private MeterReading sampleReading;

    @BeforeEach
    void setUp() {
        sampleReading = new MeterReading();
        sampleReading.setId(1L);
        sampleReading.setProsumerId(1L);
        sampleReading.setGeneratedKwh(12.5);
        sampleReading.setConsumedKwh(4.2);
    }

    @Test
    void testCreateTelemetry() throws Exception {
        when(meterReadingRepository.save(any(MeterReading.class))).thenReturn(sampleReading);

        mockMvc.perform(post("/api/telemetry")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sampleReading)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.prosumerId").value(1L))
                .andExpect(jsonPath("$.generatedKwh").value(12.5));
    }

    @Test
    void testGetAllTelemetry() throws Exception {
        when(meterReadingRepository.findAll()).thenReturn(Arrays.asList(sampleReading));

        mockMvc.perform(get("/api/telemetry"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].id").value(1L));
    }

    @Test
    void testGetTelemetryByProsumerId() throws Exception {
        when(meterReadingRepository.findByProsumerId(1L)).thenReturn(Arrays.asList(sampleReading));

        mockMvc.perform(get("/api/telemetry/prosumer/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].consumedKwh").value(4.2));
    }
}