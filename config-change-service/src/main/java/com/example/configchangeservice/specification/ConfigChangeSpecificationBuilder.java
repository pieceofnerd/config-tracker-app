package com.example.configchangeservice.specification;

import com.example.configchangeservice.dto.ConfigChangeFilter;
import com.example.configchangeservice.model.ConfigChange;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class ConfigChangeSpecificationBuilder {

    public Specification<ConfigChange> build(ConfigChangeFilter filter) {
        return Specification
                .where(ConfigChangeSpecification.isBetween(filter.start(), filter.end()))
                .and(ConfigChangeSpecification.hasConfigName(filter.configName()))
                .and(ConfigChangeSpecification.hasChangeType(filter.changeType()));
    }
}