package com.samunnati.camunda.camunda_workers.workers;

import org.springframework.stereotype.Component;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import io.camunda.client.annotation.JobWorker; // REST ActivatedJob
import io.camunda.client.api.response.ActivatedJob;

@Component
public class NotifyEmployeeWorker {
    @JobWorker(type = "notify-employee", fetchAllVariables = true)
    public void handle(ActivatedJob job) throws JsonMappingException, JsonProcessingException {
        String rawJson = job.getVariables();
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        System.out.println("\n Your Leave Application has been Approved by your Manager...! \n");
        Object jsonObject = mapper.readValue(rawJson, Object.class);
        String prettyJson = mapper.writeValueAsString(jsonObject);
        System.out.println("\n Employee Details:\n" + prettyJson);
    }
}
