package com.example.configchangeservice.dto;

import com.example.configchangeservice.model.ConfigChangeType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ConfigChangeDTO(@NotNull UUID id, @NotBlank String configId, @NotBlank String configName,
                              @NotNull ConfigChangeType changeType, String oldValue,
                              String newValue, String description, @NotBlank String changedBy) {

}