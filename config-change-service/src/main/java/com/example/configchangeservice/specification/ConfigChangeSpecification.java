package com.example.configchangeservice.specification;

import com.example.configchangeservice.model.ConfigChange;
import com.example.configchangeservice.model.ConfigChangeType;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class ConfigChangeSpecification {

    public static Specification<ConfigChange> hasConfigName(String configName) {
        return (root, query, criteriaBuilder) ->
                configName == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("configName"), configName);
    }

    public static Specification<ConfigChange> hasChangeType(ConfigChangeType changeType) {
        return (root, query, criteriaBuilder) ->
                changeType == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("changeType"), changeType);
    }

    public static Specification<ConfigChange> isBetween(LocalDateTime start, LocalDateTime end) {
        return (root, query, criteriaBuilder) ->
                start == null || end == null ? criteriaBuilder.conjunction() : criteriaBuilder.between(root.get("changeAt"), start, end);
    }
}
