package com.learn.springaidemo2.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.learn.springaidemo2.model.AIResponseParser;
import com.learn.springaidemo2.model.FeedbackAnalysis;
import com.learn.springaidemo2.model.PromptTemplates;

@Service
public class SpringAIFeedbackService {

    private final ChatClient chatClient;
    
    private final AIResponseParser parser;

    public SpringAIFeedbackService(ChatClient.Builder  builder,
                                   AIResponseParser parser) {
        this.chatClient = builder.build();
        this.parser = parser;
    }

    public FeedbackAnalysis analyze(String feedback) {

        String prompt = PromptTemplates.feedbackPrompt(feedback);

        String aiResponse = chatClient
                .prompt(prompt)
                .call()
                .content();

        return parser.parseAndValidate(aiResponse);
    }
}