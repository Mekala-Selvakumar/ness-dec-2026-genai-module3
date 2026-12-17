package com.learn.springai.service;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learn.springai.client.GenAIClient;
import com.learn.springai.model.FeedbackAnalysis;

import reactor.core.publisher.Mono;

@Service
public class FeedbackService {

    private final GenAIClient client;
    private final ObjectMapper mapper = new ObjectMapper();

    public FeedbackService(GenAIClient client) {
        this.client = client;
    }

    public Mono<FeedbackAnalysis> processFeedback(String feedback) {
        return client.analyzeFeedback(feedback)
                .map(aiRawResponse -> {
                    try {
                        JsonNode root = mapper.readTree(aiRawResponse);
                        String content = root.path("choices")
                                             .get(0)
                                             .path("message")
                                             .path("content")
                                             .asText();

                        FeedbackAnalysis analysis = mapper.readValue(content, FeedbackAnalysis.class);

                        if ("Negative".equalsIgnoreCase(analysis.getSentiment())) {
                            System.out.println("🚨 ALERT: Negative feedback detected!");
                        }

                        return analysis;
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to parse AI response", e);
                    }
                });
    }

}
