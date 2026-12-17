package com.example.webclientdemo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.webclientdemo.model.FeedbackAnalysis;
import com.example.webclientdemo.service.FeedbackService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public Mono<FeedbackAnalysis>  analyze(@RequestBody String feedback) {
        return service.analyze(feedback);
    }
}
