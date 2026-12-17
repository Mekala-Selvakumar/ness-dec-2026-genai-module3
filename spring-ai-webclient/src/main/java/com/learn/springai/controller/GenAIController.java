package com.learn.springai.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springai.client.GenAIClient;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/ai")
public class GenAIController {

    private final GenAIClient client;

    public GenAIController(GenAIClient client) {
        this.client = client;
    }

    @PostMapping("/chat")
    public Mono<String> chat(@RequestBody String message) {
        return client.getAIResponse(message);
    }
}

