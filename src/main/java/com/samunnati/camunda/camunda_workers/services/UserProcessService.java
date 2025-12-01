package com.samunnati.camunda.camunda_workers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.samunnati.camunda.camunda_workers.entities.ProcessInstanceEntity;
import com.samunnati.camunda.camunda_workers.repositories.ProcessInstanceRepo;

import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;

@Service
public class UserProcessService {

    @Autowired
    private ZeebeClient zeebeClient;
    @Autowired
    private ProcessInstanceRepo repo;

    public UserProcessService(ZeebeClient zeebeClient, ProcessInstanceRepo repo) {
        this.zeebeClient = zeebeClient;
        this.repo = repo;

    }

    public String getProcessId(String userId) {
        return repo.findByUserId(userId)
                .map(entity -> String.valueOf(entity.getProcessInstanceKey())) // convert inside map
                .orElse("No Process Found");
    }

    public String startProcessForUser(String userId, String bpmnProcessId) {
        // User check - if user already has a process instance, return that
        if (repo.findByUserId(userId).isPresent()) {
            return "User already has a process instance : " + getProcessId(userId);
        }
        ProcessInstanceEvent processInstance = zeebeClient.newCreateInstanceCommand()
                .bpmnProcessId(bpmnProcessId)
                .latestVersion()
                .send()
                .join();
        long processInstanceKey = processInstance.getProcessInstanceKey();

        ProcessInstanceEntity entity = new ProcessInstanceEntity();
        entity.setUserId(userId);
        entity.setBpmnProcessId(bpmnProcessId);
        entity.setProcessInstanceKey(processInstanceKey);
        entity.setStatus("ACTIVE");

        repo.save(entity);

        return String.valueOf(processInstanceKey);
    }

}
