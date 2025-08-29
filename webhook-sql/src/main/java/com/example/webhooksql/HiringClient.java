package com.example.webhooksql;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class HiringClient {

    private final AppProperties properties;
    private final RestTemplate restTemplate = new RestTemplate();

    public HiringClient(AppProperties properties) {
        this.properties = properties;
    }

    public void startProcess() {
        try {
            String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

            Map<String, String> body = new HashMap<>();
            body.put("name", properties.getCandidate().getName());
            body.put("regNo", properties.getCandidate().getRegNo());
            body.put("email", properties.getCandidate().getEmail());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                String webhook = (String) response.getBody().get("webhook");
                String accessToken = (String) response.getBody().get("accessToken");

                // Solve SQL problem
                String sqlQuery = SqlSolver.getFinalQuery(
                        Integer.parseInt(properties.getCandidate().getRegNo().substring(properties.getCandidate().getRegNo().length() - 2))
                );

                // Submit solution
                submitSolution(webhook, accessToken, sqlQuery);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void submitSolution(String webhook, String token, String query) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", token);

        Map<String, String> body = new HashMap<>();
        body.put("finalQuery", query);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);
        restTemplate.postForEntity(webhook, request, String.class);
    }
}
