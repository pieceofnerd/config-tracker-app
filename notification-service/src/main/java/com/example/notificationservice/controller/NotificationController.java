package com.example.notificationservice.controller;

import com.example.notificationservice.dto.CriticalConfigChangeNotificationRequest;
import com.example.notificationservice.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/critical-config-change")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Send a critical configuration change notification")
    public void sendCriticalChangeNotification(
            @Valid @RequestBody CriticalConfigChangeNotificationRequest request) {
        notificationService.sendCriticalChangeNotification(request);
    }
}