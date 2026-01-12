package com.example.configchangeservice.mapper;

import com.example.configchangeservice.dto.ConfigChangeDTO;
import com.example.configchangeservice.model.ConfigChange;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ConfigChangeMapper {

    ConfigChangeMapper INSTANCE = Mappers.getMapper(ConfigChangeMapper.class);

    @Mapping(target = "changeAt", ignore = true)
    @Mapping(target = "critical", ignore = true)
    ConfigChange toModel(ConfigChangeDTO dto);

    ConfigChangeDTO toDTO(ConfigChange model);
}