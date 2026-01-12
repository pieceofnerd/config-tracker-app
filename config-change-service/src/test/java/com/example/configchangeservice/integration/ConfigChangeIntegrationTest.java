package com.example.configchangeservice.integration;

import com.example.configchangeservice.client.NotificationServiceClient;
import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.model.ConfigChangeType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ConfigChangeIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @MockBean
    private NotificationServiceClient notificationServiceClient;

    @Test
    public void testCreateAndRetrieveConfigChange() {
        doNothing().when(notificationServiceClient).sendNotification(any(ConfigChangeDTO.class));

        ConfigChangeDTO newConfigChange = new ConfigChangeDTO(
                UUID.randomUUID(),
                UUID.randomUUID().toString(),
                "APPROVAL_POLICY",
                ConfigChangeType.UPDATE,
                "manual",
                "auto",
                "Approval policy was automated",
                "integration-test-user"
        );

        ResponseEntity<ConfigChangeDTO> createResponse = restTemplate.postForEntity(
                "http://localhost:" + port + "/api/config-changes",
                newConfigChange,
                ConfigChangeDTO.class
        );

        assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());
        assertNotNull(createResponse.getBody());
        assertNotNull(createResponse.getBody().configId());
        assertEquals(newConfigChange.configName(), createResponse.getBody().configName());

        UUID createdConfigId = createResponse.getBody().id();
        ResponseEntity<ConfigChangeDTO> retrieveResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/config-changes/{id}",
                ConfigChangeDTO.class,
                createdConfigId
        );

        assertEquals(HttpStatus.OK, retrieveResponse.getStatusCode());
        assertNotNull(retrieveResponse.getBody());
        assertEquals(newConfigChange.configName(), retrieveResponse.getBody().configName());
        assertEquals(createdConfigId, retrieveResponse.getBody().id());
    }
}
