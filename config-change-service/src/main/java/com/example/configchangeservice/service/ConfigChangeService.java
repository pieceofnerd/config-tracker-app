package com.example.configchangeservice.service;

import com.example.configchangeservice.client.NotificationServiceClient;
import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.dto.ConfigChangeFilter;
import com.example.configchangeservice.exception.ConfigChangeNotFoundException;
import com.example.configchangeservice.exception.InvalidMoneyFormatException;
import com.example.configchangeservice.mapper.ConfigChangeMapper;
import com.example.configchangeservice.model.ConfigChange;
import com.example.configchangeservice.repository.ConfigChangeRepository;
import com.example.configchangeservice.specification.ConfigChangeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ConfigChangeService {

    private static final String CREDIT_LIMIT = "CREDIT_LIMIT";
    private static final String APPROVAL_POLICY = "APPROVAL_POLICY";

    private static final BigDecimal CRITICAL_CREDIT_LIMIT_CHANGE = BigDecimal.valueOf(10_000);

    private final ConfigChangeRepository repository;
    private final NotificationServiceClient notificationServiceClient;

    @Autowired
    public ConfigChangeService(ConfigChangeRepository repository, NotificationServiceClient notificationServiceClient) {
        this.repository = repository;
        this.notificationServiceClient = notificationServiceClient;
    }

    public ConfigChangeDTO createConfigChange(ConfigChangeDTO dto) {
        ConfigChange configChange = ConfigChangeMapper.INSTANCE.toModel(dto);

        configChange.setId(UUID.randomUUID());
        configChange.setChangeAt(LocalDateTime.now());
        configChange.setCritical(isCritical(configChange));

        ConfigChange saved = repository.save(configChange);
        ConfigChangeDTO savedDTO = ConfigChangeMapper.INSTANCE.toDTO(saved);

        if (saved.isCritical()) {
            notificationServiceClient.sendNotification(savedDTO);
        }

        return savedDTO;
    }

    @Transactional(readOnly = true)
    public List<ConfigChangeDTO> getConfigChanges(ConfigChangeFilter filter) {
        Specification<ConfigChange> spec = Specification
                .where(ConfigChangeSpecification.isBetween(filter.start(), filter.end()))
                .and(ConfigChangeSpecification.hasConfigName(filter.configName()))
                .and(ConfigChangeSpecification.hasChangeType(filter.changeType()));

        return repository.findAll(spec, Sort.by(Sort.Direction.DESC, "changeAt"))
                .stream()
                .map(ConfigChangeMapper.INSTANCE::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ConfigChangeDTO getConfigChangeById(UUID id) {
        ConfigChange entity = repository.findById(id)
                .orElseThrow(() -> new ConfigChangeNotFoundException("ConfigChange not found: " + id));

        return ConfigChangeMapper.INSTANCE.toDTO(entity);
    }

    private boolean isCritical(ConfigChange change) {
        return switch (change.getConfigName()) {
            case APPROVAL_POLICY -> true;
            case CREDIT_LIMIT -> isCreditLimitCritical(change);
            default -> false;
        };
    }

    private boolean isCreditLimitCritical(ConfigChange change) {
        BigDecimal oldValue = parseMoney(change.getOldValue());
        BigDecimal newValue = parseMoney(change.getNewValue());

        BigDecimal diff = newValue.subtract(oldValue);

        return diff.compareTo(CRITICAL_CREDIT_LIMIT_CHANGE) > 5000;
    }

    private BigDecimal parseMoney(String value) {
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw new InvalidMoneyFormatException("Invalid money value: " + value);
        }
    }
}