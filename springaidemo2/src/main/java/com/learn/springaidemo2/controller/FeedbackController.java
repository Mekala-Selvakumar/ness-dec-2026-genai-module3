package com.learn.springaidemo2.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springaidemo2.model.FeedbackAnalysis;
import com.learn.springaidemo2.service.FeedbcakService;

 
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbcakService service;

    public FeedbackController(FeedbcakService service) {
        this.service = service;
    }

    @PostMapping("/analyze")
    public String analyzeWithSpringAI(@RequestBody String feedback) {
    	
        return service.analyzeFeedback(feedback);
    }

    @PostMapping("/analyze1")
    public FeedbackAnalysis analyzeWithSpringAI1(@RequestBody String feedback) {
    	     return service.analyzeFeedback1(feedback);
    }

//    @PostMapping("/openai")
//    public String analyzeWithOpenAI(@RequestBody String feedback) {
//        return service.processWithOpenAI(feedback);
//    }
}
