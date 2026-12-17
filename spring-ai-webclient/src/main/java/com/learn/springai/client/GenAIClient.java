package com.learn.springai.client;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class GenAIClient {

    private final WebClient webClient;

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    @Value("${openai.model}")
    private String model;

    public GenAIClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> getAIResponse(String prompt) {

//        String body = """
//        {
//          "model": "%s",
//          "messages": [
//            {"role": "user", "content": "%s"}
//          ]
//        }
//        """.formatted(model, prompt);
        Map<String, Object> body = Map.of(
                "model", model,
                "input", prompt
        );

        return webClient.post()
                .uri("/responses")
                .bodyValue(body)
                .retrieve()
                .onStatus(status -> status.isError(), resp ->
                        resp.bodyToMono(String.class)
                            .flatMap(errorBody -> {
                                System.out.println("OPENAI ERROR: " + errorBody);
                                return Mono.error(new RuntimeException(errorBody));
                            })
                )
                .bodyToMono(String.class)
                .map(this::extractContent);
    }



    private String extractContent(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(json);

            for (JsonNode output : root.path("output")) {
                for (JsonNode content : output.path("content")) {
                    if ("output_text".equals(content.path("type").asText())) {
                        return content.path("text").asText();
                    }
                }
            }
            return "No text content found in response";

        } catch (Exception e) {
            return "Error parsing AI response: " + e.getMessage();
        }
    }
 }
