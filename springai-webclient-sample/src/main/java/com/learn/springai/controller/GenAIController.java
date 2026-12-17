package com.learn.springai.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.springai.model.FeedbackAnalysis;
import com.learn.springai.service.FeedbackService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/feedback")
public class GenAIController {

	    private final FeedbackService feedbackService;

	     public GenAIController(FeedbackService  service) {
	        this.feedbackService = service;
	    }

	     @PostMapping("/analyze")
	     public Mono<FeedbackAnalysis> analyze(@RequestBody String feedback) {
	    	 System.out.println(feedback);
	         return feedbackService.processFeedback(feedback);
	         // WebFlux subscribes to this Mono automatically — no .block() needed
	     }

	}


