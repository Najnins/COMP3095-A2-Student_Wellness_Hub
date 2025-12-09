package com.gbc.goal.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.Arrays;
import java.util.List;

@Component
public class WellnessClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<String> getResourcesByCategory(String category) {
        String url = "http://localhost:8081/api/resources/category/" + category;
        String[] response = restTemplate.getForObject(url, String[].class);
        return Arrays.asList(response);
    }
}
