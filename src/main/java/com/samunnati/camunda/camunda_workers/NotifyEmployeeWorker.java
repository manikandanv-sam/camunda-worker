package com.samunnati.camunda.camunda_workers;

import org.springframework.beans.factory.annotation.Autowired;

// import io.camunda.client.api.worker.JobClient;
// import io.camunda.zeebe.gateway.protocol.GatewayOuterClass.ActivatedJob;

import org.springframework.stereotype.Component;

import io.camunda.client.CamundaClient;
import io.camunda.client.annotation.JobWorker;

@Component
public class NotifyEmployeeWorker {

    private boolean executed = false;

    @JobWorker(type = "notify-employee")
    public void handle() {
        if (executed) {
            return;
        }
        executed = true;
        System.out.println(">>> Notify Employee Worker Executed");
    }
}
