package com.ecogrid.settlementservice.controller;

import com.ecogrid.settlementservice.model.SettlementRecord;
import com.ecogrid.settlementservice.repository.SettlementRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SettlementController.class)
class SettlementControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SettlementRepository settlementRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private SettlementRecord sampleRecord;

    @BeforeEach
    void setUp() {
        sampleRecord = new SettlementRecord(1L, 1L, 2L, 32.50, "PAID");
        sampleRecord.setId(1L);
    }

    @Test
    void testCreateSettlement() throws Exception {
        when(settlementRepository.save(any(SettlementRecord.class))).thenReturn(sampleRecord);

        mockMvc.perform(post("/api/settlement")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sampleRecord)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.paymentStatus").value("PAID"));
    }

    @Test
    void testGetAllSettlements() throws Exception {
        when(settlementRepository.findAll()).thenReturn(Arrays.asList(sampleRecord));

        mockMvc.perform(get("/api/settlement"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].amountInr").value(32.50));
    }

    @Test
    void testGetSettlementById_Found() throws Exception {
        when(settlementRepository.findById(1L)).thenReturn(Optional.of(sampleRecord));

        mockMvc.perform(get("/api/settlement/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.matchId").value(1L));
    }

    @Test
    void testGetSettlementById_NotFound() throws Exception {
        when(settlementRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/settlement/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateSettlement() throws Exception {
        SettlementRecord updatedRecord = new SettlementRecord(1L, 1L, 2L, 45.00, "SETTLED");
        updatedRecord.setId(1L);

        when(settlementRepository.findById(1L)).thenReturn(Optional.of(sampleRecord));
        when(settlementRepository.save(any(SettlementRecord.class))).thenReturn(updatedRecord);

        mockMvc.perform(put("/api/settlement/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedRecord)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentStatus").value("SETTLED"))
                .andExpect(jsonPath("$.amountInr").value(45.00));
    }

    @Test
    void testDeleteSettlement() throws Exception {
        when(settlementRepository.existsById(1L)).thenReturn(true);
        doNothing().when(settlementRepository).deleteById(1L);

        mockMvc.perform(delete("/api/settlement/1"))
                .andExpect(status().isNoContent());
    }
}