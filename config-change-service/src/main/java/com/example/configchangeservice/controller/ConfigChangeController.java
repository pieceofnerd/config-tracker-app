package com.example.configchangeservice.controller;

import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.dto.ConfigChangeFilter;
import com.example.configchangeservice.service.ConfigChangeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/config-changes")
@Validated
public class ConfigChangeController {

    private final ConfigChangeService configChangeService;

    @Autowired
    public ConfigChangeController(ConfigChangeService configChangeService) {
        this.configChangeService = configChangeService;
    }

    @Operation(summary = "Create a new config change")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Config change created"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<ConfigChangeDTO> createConfigChange(@Valid @RequestBody ConfigChangeDTO dto) {
        ConfigChangeDTO created = configChangeService.createConfigChange(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Get config changes with optional filters")
    @ApiResponse(responseCode = "200", description = "List of config changes")
    @GetMapping
    public ResponseEntity<List<ConfigChangeDTO>> getConfigChanges(@Valid ConfigChangeFilter filter) {
        List<ConfigChangeDTO> changes = configChangeService.getConfigChanges(filter);
        return ResponseEntity.ok(changes);
    }

    @Operation(summary = "Get config change by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Config change found"),
            @ApiResponse(responseCode = "404", description = "Config change not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ConfigChangeDTO> getById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(configChangeService.getConfigChangeById(id));
    }
}