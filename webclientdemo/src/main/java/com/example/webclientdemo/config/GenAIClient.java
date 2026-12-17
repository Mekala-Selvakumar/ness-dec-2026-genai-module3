package com.example.webclientdemo.config;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class GenAIClient {

    private final WebClient webClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public GenAIClient(@Qualifier("openAIWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> getAIResponse(String prompt) {

        Map<String, Object> request = Map.of(
                "model", "gpt-4o-mini",
                "messages", List.of(
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0
        );

        return webClient.post()
        		.uri("/v1/chat/completions")  
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .map(response -> {
                    try {
                        JsonNode root = mapper.readTree(response);
                        return root
                                .path("choices")
                                .get(0)
                                .path("message")
                                .path("content")
                                 .asText();
                    } catch (Exception e) {
                        throw new RuntimeException("Parse error", e);
                    }
                });


         

     }
}

