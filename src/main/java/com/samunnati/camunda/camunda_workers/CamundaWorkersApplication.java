package com.samunnati.camunda.camunda_workers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.camunda.client.annotation.Deployment;

@SpringBootApplication
@Deployment(resources = {
		"leave-application.bpmn",
		"leave-application-form.form",
		"manager-approval-form.form"
})
public class CamundaWorkersApplication {

	public static void main(String[] args) {
		SpringApplication.run(CamundaWorkersApplication.class, args);
	}

}
