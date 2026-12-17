package com.learn.genaispringdemo.controller;

 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.genaispringdemo.dto.ChatRequest;
import com.learn.genaispringdemo.dto.ChatResponse;
import com.learn.genaispringdemo.dto.TopicResponse;
import com.learn.genaispringdemo.service.GenAIService;

 
@RestController
@RequestMapping("/api/genai")
public class GenAIController {

    private final GenAIService genAIService;

    public GenAIController(GenAIService genAIService) {
        this.genAIService = genAIService;
    }

//    @GetMapping("/chat")
//    public String chat(@RequestParam String message) {
//        return genAIService.askAI(message);
//    }
    
    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String aiReply = genAIService.askAI(request.getMessage());
        return new ChatResponse(aiReply);
    }
    
    @PostMapping("/json")
    public TopicResponse entityChat(@RequestBody ChatRequest request) {
    	return genAIService.askStructured(request.getMessage());
    }

    

}
