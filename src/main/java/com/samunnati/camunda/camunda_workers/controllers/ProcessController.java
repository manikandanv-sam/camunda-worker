package com.samunnati.camunda.camunda_workers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.samunnati.camunda.camunda_workers.services.UserProcessService;

@RestController
@RequestMapping("/process")
public class ProcessController {
    @Autowired
    private UserProcessService userProcessService;

    @PostMapping("/getProcessId")
    public String getProcessId(@RequestParam String userId) {
        return this.userProcessService.getProcessId(userId);
    }

    @PostMapping("/startProcess")
    public String startProcess(@RequestParam String userId,
            @RequestParam String bpmnProcessId) {
        return userProcessService.startProcessForUser(userId, bpmnProcessId);
    }
}
