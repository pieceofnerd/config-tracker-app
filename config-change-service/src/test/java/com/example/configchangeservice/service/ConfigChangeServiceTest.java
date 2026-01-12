package com.example.configchangeservice.service;

import com.example.configchangeservice.client.NotificationServiceClient;
import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.model.ConfigChange;
import com.example.configchangeservice.model.ConfigChangeType;
import com.example.configchangeservice.repository.ConfigChangeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ConfigChangeServiceTest {

    @Mock
    private ConfigChangeRepository repository;

    @Mock
    private NotificationServiceClient notificationServiceClient;

    @InjectMocks
    private ConfigChangeService service;

    @Test
    public void testCreateConfigChange() {
        ConfigChangeDTO dto = new ConfigChangeDTO(UUID.randomUUID(), UUID.randomUUID().toString(), "CREDIT_LIMIT", ConfigChangeType.UPDATE, "1000", "20000", null, "user");

        ConfigChange saved = new ConfigChange();
        saved.setId(UUID.randomUUID());
        saved.setConfigId(dto.configId());
        saved.setConfigName(dto.configName());
        saved.setChangeType(dto.changeType());
        saved.setOldValue(dto.oldValue());
        saved.setNewValue(dto.newValue());
        saved.setDescription(dto.description());
        saved.setChangedBy(dto.changedBy());


        when(repository.save(any(ConfigChange.class))).thenReturn(saved);

        ConfigChangeDTO result = service.createConfigChange(dto);

        assertNotNull(result);
        verify(repository).save(any(ConfigChange.class));
    }

    @Test
    public void testGetConfigChangeById() {
        UUID id = UUID.randomUUID();
        ConfigChange change = new ConfigChange();
        change.setId(id);

        when(repository.findById(id)).thenReturn(Optional.of(change));

        ConfigChangeDTO result = service.getConfigChangeById(id);

        assertNotNull(result);
        verify(repository).findById(id);
    }
}