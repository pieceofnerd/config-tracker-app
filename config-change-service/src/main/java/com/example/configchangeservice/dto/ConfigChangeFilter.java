package com.example.configchangeservice.dto;

import com.example.configchangeservice.model.ConfigChangeType;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public record ConfigChangeFilter(
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime start,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime end,
        String configName,
        ConfigChangeType changeType
) {
}
