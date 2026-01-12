package com.example.notificationservice.service;

import com.example.notificationservice.NotificationDeliveryException;
import com.example.notificationservice.dto.CriticalConfigChangeNotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import static com.example.notificationservice.util.NotificationUtils.*;

@Service
public class NotificationService {
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    private final JavaMailSender mailSender;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendCriticalChangeNotification(CriticalConfigChangeNotificationRequest request) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(SENDER);
            message.setTo(MANAGER_GROUP);
            message.setSubject(SUBJECT);
            message.setText(buildCriticalChangeEmail(request));

            mailSender.send(message);

            logger.info("Notification sent successfully for id={}", request.id());

        } catch (Exception e) {
            logger.error("Failed to send notification for id={}", request.id(), e);
            throw new NotificationDeliveryException("Failed to send notification email");
        }
    }

    public String buildCriticalChangeEmail(CriticalConfigChangeNotificationRequest change) {
        return String.format(
                """
                        A critical configuration change has occurred.
                        
                        Change ID: %s
                        Configuration Name: %s
                        Change Type: %s
                        Old Value: %s
                        New Value: %s
                        Description: %s
                        Changed By: %s
                        """,
                change.id(),
                change.configName(),
                change.changeType(),
                change.oldValue(),
                change.newValue(),
                change.description(),
                change.changedBy()
        );
    }
}