package com.ecogrid.matchingservice.controller;

import com.ecogrid.matchingservice.model.EnergyOrder;
import com.ecogrid.matchingservice.repository.EnergyOrderRepository;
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

@WebMvcTest(MatchingController.class)
class MatchingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EnergyOrderRepository energyOrderRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private EnergyOrder sampleOrder;

    @BeforeEach
    void setUp() {
        sampleOrder = new EnergyOrder(1L, 2L, 5.0, 6.50, "PENDING");
        sampleOrder.setId(1L);
    }

    @Test
    void testCreateMatch() throws Exception {
        when(energyOrderRepository.save(any(EnergyOrder.class))).thenReturn(sampleOrder);

        mockMvc.perform(post("/api/matching")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sampleOrder)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.status").value("PENDING"));
    }

    @Test
    void testGetAllMatches() throws Exception {
        when(energyOrderRepository.findAll()).thenReturn(Arrays.asList(sampleOrder));

        mockMvc.perform(get("/api/matching"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].energyUnitsKwh").value(5.0));
    }

    @Test
    void testGetMatchById_Found() throws Exception {
        when(energyOrderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));

        mockMvc.perform(get("/api/matching/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.producerId").value(1L));
    }

    @Test
    void testGetMatchById_NotFound() throws Exception {
        when(energyOrderRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/matching/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateMatch() throws Exception {
        EnergyOrder updatedOrder = new EnergyOrder(1L, 2L, 5.0, 6.50, "COMPLETED");
        updatedOrder.setId(1L);

        when(energyOrderRepository.findById(1L)).thenReturn(Optional.of(sampleOrder));
        when(energyOrderRepository.save(any(EnergyOrder.class))).thenReturn(updatedOrder);

        mockMvc.perform(put("/api/matching/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedOrder)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"));
    }

    @Test
    void testDeleteMatch() throws Exception {
        when(energyOrderRepository.existsById(1L)).thenReturn(true);
        doNothing().when(energyOrderRepository).deleteById(1L);

        mockMvc.perform(delete("/api/matching/1"))
                .andExpect(status().isNoContent());
    }
}