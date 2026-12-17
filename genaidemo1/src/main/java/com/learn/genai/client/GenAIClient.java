package com.learn.genai.client;

 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Component
public class GenAIClient {

    @Value("${genai.api.url}")
    private String apiUrl;

    @Value("${genai.api.key}")
    private String apiKey;

    @Value("${genai.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();

    public String callGenAI(String prompt) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> message = Map.of(
                "role", "user",
                "content", prompt
        );

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("messages", List.of(message));

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(apiUrl, entity, Map.class);

        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.getBody().get("choices");

        Map<String, Object> msg =
                (Map<String, Object>) choices.get(0).get("message");

        return msg.get("content").toString();
    }
}

//@Service
//public class GenAIClient {
//
//    @Value("${openai.api.key}")
//    private String apiKey;
//
//    @Value("${openai.url}")
//    private String apiUrl;
//
//    private final RestTemplate restTemplate = new RestTemplate();
//
//    public String getAIResponse(String prompt) {
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBearerAuth(apiKey);
//
//        String body = """
//        {
//          "model": "gpt-4o-mini",
//          "messages": [
//            {"role": "user", "content": "%s"}
//          ]
//        }
//        """.formatted(prompt);
//
//        HttpEntity<String> entity = new HttpEntity<>(body, headers);
//
//        ResponseEntity<String> response =
//                restTemplate.exchange(apiUrl, HttpMethod.POST, entity, String.class);
//
//        return response.getBody();
//    }
//}
