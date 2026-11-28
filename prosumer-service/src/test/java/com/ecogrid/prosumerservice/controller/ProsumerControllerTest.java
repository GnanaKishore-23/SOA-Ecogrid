package com.ecogrid.prosumerservice.controller;

import com.ecogrid.prosumerservice.model.ProsumerProfile;
import com.ecogrid.prosumerservice.repository.ProsumerRepository;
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

@WebMvcTest(ProsumerController.class)
class ProsumerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProsumerRepository prosumerRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private ProsumerProfile sampleProsumer;

    @BeforeEach
    void setUp() {
        sampleProsumer = new ProsumerProfile();
        sampleProsumer.setId(1L);
        sampleProsumer.setName("Gnana kishore R");
        sampleProsumer.setEnergyType("SOLAR");
        sampleProsumer.setSurplusCapacityKw(2.5);
        sampleProsumer.setLocationGridZone("ZONE-A");
    }

    @Test
    void testCreateProsumer() throws Exception {
        when(prosumerRepository.save(any(ProsumerProfile.class))).thenReturn(sampleProsumer);

        mockMvc.perform(post("/api/prosumers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(sampleProsumer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Gnana kishore R"))
                .andExpect(jsonPath("$.energyType").value("SOLAR"));
    }

    @Test
    void testGetAllProsumers() throws Exception {
        when(prosumerRepository.findAll()).thenReturn(Arrays.asList(sampleProsumer));

        mockMvc.perform(get("/api/prosumers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].locationGridZone").value("ZONE-A"));
    }

    @Test
    void testGetProsumerById_Found() throws Exception {
        when(prosumerRepository.findById(1L)).thenReturn(Optional.of(sampleProsumer));

        mockMvc.perform(get("/api/prosumers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.surplusCapacityKw").value(2.5));
    }

    @Test
    void testGetProsumerById_NotFound() throws Exception {
        when(prosumerRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/prosumers/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateProsumer() throws Exception {
        ProsumerProfile updatedProsumer = new ProsumerProfile();
        updatedProsumer.setId(1L);
        updatedProsumer.setName("Gnana kishore R");
        updatedProsumer.setEnergyType("SOLAR");
        updatedProsumer.setSurplusCapacityKw(5.0);
        updatedProsumer.setLocationGridZone("ZONE-A");

        when(prosumerRepository.findById(1L)).thenReturn(Optional.of(sampleProsumer));
        when(prosumerRepository.save(any(ProsumerProfile.class))).thenReturn(updatedProsumer);

        mockMvc.perform(put("/api/prosumers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedProsumer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.surplusCapacityKw").value(5.0));
    }

    @Test
    void testDeleteProsumer() throws Exception {
        when(prosumerRepository.existsById(1L)).thenReturn(true);
        doNothing().when(prosumerRepository).deleteById(1L);

        mockMvc.perform(delete("/api/prosumers/1"))
                .andExpect(status().isNoContent());
    }
}