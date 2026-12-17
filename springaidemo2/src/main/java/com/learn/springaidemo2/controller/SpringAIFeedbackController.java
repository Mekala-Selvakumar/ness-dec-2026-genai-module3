package com.learn.springaidemo2.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springaidemo2.model.FeedbackAnalysis;
import com.learn.springaidemo2.service.SpringAIFeedbackService;

@RestController
@RequestMapping("/api")
public class SpringAIFeedbackController {

    private final SpringAIFeedbackService service;

    public SpringAIFeedbackController(SpringAIFeedbackService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public FeedbackAnalysis analyze(@RequestBody String feedback) {
        return service.analyze(feedback);
    }
}
