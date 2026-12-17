package com.example.webclientdemo.model;

public class PromptTemplates {

    public static String feedbackPrompt(String feedback) {
        return """
        Analyze the customer feedback and respond ONLY in this JSON format:

        {
          "sentiment": "Positive | Negative | Mixed",
          "issue": "",
          "suggestion": ""
        }

        Feedback: %s
        """.formatted(feedback);
    }
}
