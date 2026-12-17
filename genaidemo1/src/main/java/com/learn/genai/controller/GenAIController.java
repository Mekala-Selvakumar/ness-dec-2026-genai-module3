package com.learn.genai.controller;

 

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.genai.service.GenAIService;

@RestController
@RequestMapping("/api/genai")
public class GenAIController {

    private final GenAIService service;

    public GenAIController(GenAIService service) {
        this.service = service;
    }

    // 1. Chatbot
    @PostMapping("/chat")
    public String chat(@RequestBody Map<String, String> req) {
    	System.out.println("Chat : " +req);
        return service.askAI(req.get("message"));
    }

    // 2. Summarizer
    @PostMapping("/summarize")
    public String summarize(@RequestBody Map<String, String> req) {
        String prompt = "Summarize this:\n" + req.get("text");
        return service.askAI(prompt);
    }

    // 3. Email Generator
    @PostMapping("/email")
    public String generateEmail(@RequestBody Map<String, String> req) {
        String prompt = "Write a professional email about: " + req.get("topic");
        return service.askAI(prompt);
    }

    // 4. Feedback Analyzer
    @PostMapping("/feedback")
    public String analyzeFeedback(@RequestBody Map<String, String> req) {
        String prompt = """
                Analyze this feedback and return:
                Sentiment, Positive, Negative, Suggestion.

                Feedback: %s
                """.formatted(req.get("feedback"));
        return service.askAI(prompt);
    }

    // 5. Code Generator
    @PostMapping("/code")
    public String generateCode(@RequestBody Map<String, String> req) {
    	String prompt="""
    			You are a computer programming  expert. ANswer only Computer related
    			question. Dont't anwer any other quetions. Gently says out of scope
    			question: %s
    			""".formatted(req.get("prompt"));
        return service.askAI(prompt);
    }
}
