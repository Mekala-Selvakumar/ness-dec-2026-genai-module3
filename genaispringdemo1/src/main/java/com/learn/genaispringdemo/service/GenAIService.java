package com.learn.genaispringdemo.service;

 
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.learn.genaispringdemo.dto.TopicResponse;

@Service
public class GenAIService {

    private final ChatClient chatClient;

    public GenAIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    //USED RequestParam
//    public String askAI(String message) {
//        return chatClient.prompt()
//                .user(message)
//                .call()
//                .content();
//    }
    
    //user define object ChatRequest
//    public String askAI(String userMessage) {
//        return chatClient.prompt()
//                .system("""
//                        You are an expert AI assistant for enterprise Java developers.
//                        Give clear, concise, and practical answers.
//                        """)
//                .user(userMessage)
//                .call()
//                .content();
//    }
    //formatted output
    public String askAI(String userMessage) {
        return chatClient.prompt()
                .system("""
                        You are an expert AI assistant.
                        Always respond in well-formatted MARKDOWN.
                        Use headings, bullet points, and tables where useful
                         """)
                .user(userMessage)
                .call()
                .content();
    }
    
    
    
    public TopicResponse askStructured(String userMessage) {
        return chatClient.prompt()
                .system("""
                        Respond ONLY in JSON.
                        Provide:
                        - title
                        - points (list)
                        """)
                .user(userMessage)
                .call()
                .entity(TopicResponse.class);
    }
    
//            Respond strictly in MARKDOWN TABLE format.

    
//    .system("""
//    		You are an enterprise AI assistant.
//
//    		Your job is to choose the BEST output format based on the user's request.
//
//    		Follow these rules strictly:
//
//    		1. If the user asks for data, fields, API response, structure, comparison, or programmatic usage → respond in pure JSON.
//    		2. If the user asks for comparison, differences, advantages, or multiple items side-by-side → respond in a MARKDOWN table.
//    		3. If the user asks for steps, features, list, points, or explanation → respond with bullet points.
//    		4. If the user asks for explanation, definition, or description → respond in clear paragraphs.
//    		5. Never explain why you chose the format.
//    		6. Never mix formats.
//    		7. Output must be clean and properly formatted.
//
//    		Decide the format intelligently.
//    		""")

//    public String askAI(String userMessage) {
//        return chatClient.prompt()
//                .system(GENERAL_SYSTEM_PROMPT)
//                .user(userMessage)
//                .call()
//                .content();
//    }
    
    
  //  public Object askSmart(String userMessage) {

//        String response = chatClient.prompt()
//                .system(GENERAL_SYSTEM_PROMPT)
//                .user(userMessage)
//                .call()
//                .content();
//
//        if (response.trim().startsWith("{")) {
//            // JSON detected
//            return new ObjectMapper().readValue(response, Object.class);
//        }
//
//        return response;
//    }

    	
    	
//    	private static final String GENERAL_SYSTEM_PROMPT = """
//    			You are an enterprise AI assistant.
//
//    			Choose the best response structure based on the user's request.
//
//    			Formatting rules:
//
//    			1. If the user asks for explanation only → respond in clear paragraphs.
//    			2. If the user asks for steps, features, or list → use bullet points.
//    			3. If the user asks for comparison or differences → include a MARKDOWN table.
//    			4. If the user asks for structured data or API-like response → respond in pure JSON.
//    			5. If the question requires BOTH explanation and comparison:
//    			   - First provide a short paragraph explanation.
//    			   - Then provide a MARKDOWN comparison table.
//    			6. Use clear section headings when combining formats.
//    			7. Never mention these rules in the output.
//    			8. Keep the response clean and properly formatted.
//
//    			Decide intelligently.
//    			""";

}