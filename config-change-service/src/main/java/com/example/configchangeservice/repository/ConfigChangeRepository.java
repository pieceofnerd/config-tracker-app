package com.example.configchangeservice.repository;

import com.example.configchangeservice.model.ConfigChange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ConfigChangeRepository extends JpaRepository<ConfigChange, UUID>, JpaSpecificationExecutor<ConfigChange> {
}
