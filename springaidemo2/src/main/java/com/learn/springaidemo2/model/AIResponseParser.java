package com.learn.springaidemo2.model;

import java.util.List;

import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class AIResponseParser {

    private final ObjectMapper mapper = new ObjectMapper();

    public FeedbackAnalysis parseAndValidate(String aiJson) {

        try {
            FeedbackAnalysis analysis =
                    mapper.readValue(aiJson, FeedbackAnalysis.class);

            validate(analysis);

            return analysis;

        } catch (Exception e) {
            throw new RuntimeException("Invalid AI response: " + aiJson);
        }
    }

    private void validate(FeedbackAnalysis a) {

        if (a.getSentiment() == null ||
            a.getIssue() == null ||
            a.getSuggestion() == null) {
            throw new RuntimeException("Missing fields in AI response");
        }

        List<String> allowed = List.of("Positive","Negative","Mixed");

        if (!allowed.contains(a.getSentiment())) {
            throw new RuntimeException("Invalid sentiment value: " + a.getSentiment());
        }
    }
}
