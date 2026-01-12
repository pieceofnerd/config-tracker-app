package com.example.configchangeservice.controller;

import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.model.ConfigChangeType;
import com.example.configchangeservice.service.ConfigChangeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ConfigChangeController.class)
public class ConfigChangeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ConfigChangeService configChangeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateConfigChange() throws Exception {
        ConfigChangeDTO dto = new ConfigChangeDTO(UUID.randomUUID(), UUID.randomUUID().toString(), "testConfig", ConfigChangeType.UPDATE, "old", "new", null, "user");
        when(configChangeService.createConfigChange(any(ConfigChangeDTO.class))).thenReturn(dto);

        mockMvc.perform(post("/api/config-changes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.configId").value(dto.configId()));
    }

    @Test
    public void testGetConfigChanges() throws Exception {
        ConfigChangeDTO dto = new ConfigChangeDTO(UUID.randomUUID(), UUID.randomUUID().toString(), "testConfig", ConfigChangeType.UPDATE, "old", "new", "desc", "user");
        when(configChangeService.getConfigChanges(any())).thenReturn(Collections.singletonList(dto));

        mockMvc.perform(get("/api/config-changes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].configId").value(dto.configId()));
    }

    @Test
    public void testGetById() throws Exception {
        UUID id = UUID.randomUUID();
        ConfigChangeDTO dto = new ConfigChangeDTO(id, UUID.randomUUID().toString(), "testConfig", ConfigChangeType.UPDATE, "old", "new", "desc", "user");
        when(configChangeService.getConfigChangeById(id)).thenReturn(dto);

        mockMvc.perform(get("/api/config-changes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.configId").value(id.toString()));
    }
}