package com.bajajfinserv.java_qualifier;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootApplication
public class JavaQualifierApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(JavaQualifierApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        // Step 1: Call generateWebhook
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        String body = "{ \"name\": \"Roopa Mahalakshmi\", \"regNo\": \"22BCE9277\", \"email\": \"mahalakshmi.22bce9277@vitapstudent.ac.in\" }";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        System.out.println("Calling generateWebhook...");
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(response.getBody());

      
		String webhookUrl = json.get("webhook").asText();
          String accessToken = json.get("accessToken").asText();

           System.out.println("Webhook: " + webhookUrl);
           System.out.println("Token: " + accessToken);
        // Step 2: SQL solution (replace this later with your final query)
        String finalQuery = "SELECT * FROM Employees WHERE id % 100 = 77"; 

        // Step 3: Post final query
        headers.setBearerAuth(accessToken);
        String ansBody = "{ \"finalQuery\": \"" + finalQuery + "\" }";
        HttpEntity<String> ansEntity = new HttpEntity<>(ansBody, headers);

        ResponseEntity<String> ansResponse = restTemplate.postForEntity(webhookUrl, ansEntity, String.class);
        System.out.println("Submission Response: " + ansResponse.getBody());
    }
}