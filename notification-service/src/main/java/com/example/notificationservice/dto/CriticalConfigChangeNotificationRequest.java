package com.example.notificationservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CriticalConfigChangeNotificationRequest(
        @NotNull
        UUID id,
        @NotBlank
        String configName,
        @NotBlank
        String changeType,
        String oldValue,
        String newValue,
        String description,
        @NotBlank
        String changedBy
) {
}