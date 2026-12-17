package com.learn.genai.service;

 
import org.springframework.stereotype.Service;

import com.learn.genai.client.GenAIClient;


@Service
public class GenAIService {

    private final GenAIClient client;

    public GenAIService(GenAIClient client) {
        this.client = client;
    }

    public String askAI(String prompt) {
        return client.callGenAI(prompt);
    }
}