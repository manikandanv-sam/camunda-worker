package com.samunnati.camunda.camunda_workers.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import com.samunnati.camunda.camunda_workers.entities.ProcessInstanceEntity;

public interface ProcessInstanceRepo extends JpaRepository<ProcessInstanceEntity, Long> {

    Optional<ProcessInstanceEntity> findByUserId(String userId);

}