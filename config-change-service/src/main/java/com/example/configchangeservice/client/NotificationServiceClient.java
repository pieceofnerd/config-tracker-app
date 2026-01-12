
package com.example.configchangeservice.client;

import com.example.configchangeservice.dto.ConfigChangeDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class NotificationServiceClient {

    private final WebClient webClient;

    public NotificationServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public void sendNotification(ConfigChangeDTO configChange) {
        webClient.post()
                .uri("/notifications/manual-approval")
                .body(Mono.just(configChange), ConfigChangeDTO.class)
                .retrieve()
                .bodyToMono(Void.class)
                .subscribe();
    }
}
