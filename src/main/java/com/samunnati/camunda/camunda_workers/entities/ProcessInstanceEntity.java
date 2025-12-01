package com.samunnati.camunda.camunda_workers.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "process_instance")
public class ProcessInstanceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    private Long processInstanceKey;

    private String bpmnProcessId;

    private String status; // ACTIVE / COMPLETED

    private LocalDateTime createdAt = LocalDateTime.now();

}
