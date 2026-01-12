package com.example.notificationservice.service;

import com.example.notificationservice.dto.CriticalConfigChangeNotificationRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private NotificationService notificationService;

    @Test
    public void testSendCriticalChangeNotification() {
        CriticalConfigChangeNotificationRequest request = new CriticalConfigChangeNotificationRequest(
                UUID.randomUUID(),
                "test-config",
                "UPDATE",
                "old-value",
                "new-value",
                "description",
                "test-user"
        );

        notificationService.sendCriticalChangeNotification(request);

        verify(mailSender).send(org.mockito.ArgumentMatchers.any(SimpleMailMessage.class));
    }
}