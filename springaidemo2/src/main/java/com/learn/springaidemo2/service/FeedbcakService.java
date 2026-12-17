package com.learn.springaidemo2.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.learn.springaidemo2.model.FeedbackAnalysis;

import tools.jackson.databind.ObjectMapper;

@Service
public class   FeedbcakService {

    private final ChatClient chatClient;

    public FeedbcakService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String analyzeFeedback(String feedback) {

        String prompt = """
        Analyze this customer feedback and respond in JSON with:
        sentiment, issue, suggestion.
        Feedback: %s
        """.formatted(feedback);
   
       return chatClient.prompt(prompt).call().content();
    }
    
    public  FeedbackAnalysis analyzeFeedback1(String feedback) {

        String prompt = """
        		 Analyze this customer feedback and respond ONLY in valid JSON. 
        		 Do not add explanation.

        			{
        			"sentiment": "",
        			"issue": "",
        			"suggestion": ""
        			}
        		Feedback :%s

        """.formatted(feedback);
        
       FeedbackAnalysis result = chatClient.prompt(prompt).call().entity(FeedbackAnalysis.class);
       System.out.println(result);
       return  result;
    }
   
    public  static FeedbackAnalysis parseAIResponse(String aiJson) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(aiJson, FeedbackAnalysis.class);
        } catch (Exception e) {
            throw new RuntimeException("Invalid AI response format");
        }
    }

}
