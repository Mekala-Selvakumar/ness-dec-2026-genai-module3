package com.example.webclientdemo.service;

import org.springframework.stereotype.Service;

import com.example.webclientdemo.config.GenAIClient;
import com.example.webclientdemo.model.AIResponseParser;
import com.example.webclientdemo.model.FeedbackAnalysis;
import com.example.webclientdemo.model.PromptTemplates;

import reactor.core.publisher.Mono;

@Service
public class FeedbackService {

    private final GenAIClient client;
    private final AIResponseParser parser;

    public FeedbackService(GenAIClient client, AIResponseParser parser) {
        this.client = client;
        this.parser = parser;
    }

    public Mono<FeedbackAnalysis> analyze(String feedback) {
        String prompt = PromptTemplates.feedbackPrompt(feedback);
        return client.getAIResponse(prompt)
                .map(parser::parseAndValidate);
    }
}
