package com.learn.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.learn.demo.dto.CategorizedExpense;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ExpenseAiService {

    @Value("${openai.api.key}") private String apiKey;
    @Value("${openai.api.url}") private String apiUrl;
    @Value("${openai.model}")   private String model;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

     public List<CategorizedExpense> categorize(List<String> expenses) throws Exception {
        String prompt = buildPrompt(expenses);       // Step 1: build the prompt
        System.out.println(prompt);
        String rawJson = callLlm(prompt);            // Step 2: send to LLM, get JSON string back
       System.out.println(rawJson);
        return parseResponse(expenses, rawJson);     // Step 3: map JSON back to Java objects
    }

    private String buildPrompt(List<String> expenses) {
        StringBuilder sb = new StringBuilder();
        sb.append("You are an accounting assistant. ");
        sb.append("Categorize each expense into ONE of: ");
        sb.append("Travel, Meals, SaaS, Office, Hardware, Marketing, Other.\n");
        sb.append("Return a JSON array like: [{\"Expense\":\"Uber to airport\",\"category\":\"Travel\",\"confidence\":\"HIGH\"}]\n");
        sb.append("Expenses:\n");
        for (int i = 0; i < expenses.size(); i++) {
            sb.append((i + 1) + ". " + expenses.get(i) + "\n");
        }
        sb.append("Return ONLY the JSON array. No explanation.");
        return sb.toString();
    }


    private String callLlm(String prompt) throws Exception {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("input", prompt);   // <-- NOT messages
        body.put("temperature", 0.1);

        HttpEntity<Map<String, Object>> req = new HttpEntity<>(body, headers);

        ResponseEntity<String> res =
                restTemplate.postForEntity(apiUrl, req, String.class);

        System.out.println("OpenAI Raw Response: " + res.getBody());

        JsonNode root = mapper.readTree(res.getBody());

        // NEW way to extract text from Responses API
        String content = root.path("output")
                .get(0)
                .path("content")
                .get(0)
                .path("text")
                .asText();

        return content;
    }
    private String cleanJson(String raw) {
        return raw
                .replace("```json", "")
                .replace("```", "")
                .trim();
    }


    private List<CategorizedExpense> parseResponse(
            List<String> expenses, String rawJson) throws Exception {

//        JsonNode arr = mapper.readTree(rawJson);  // rawJson is a JSON array from LLM
      
    	String cleaned = cleanJson(rawJson);
    	JsonNode arr = mapper.readTree(cleaned);
    	List<CategorizedExpense> result = new ArrayList<>();

        for (int i = 0; i < expenses.size(); i++) {
            JsonNode item = arr.get(i);
            String category   = item.path("category").asText("Other");  // fallback: Other
            String confidence = item.path("confidence").asText("LOW");   // fallback: LOW
            result.add(new CategorizedExpense(expenses.get(i), category, confidence));
        }
        return result;
    }
}

//private String callLlm(String prompt) throws Exception {
//HttpHeaders headers = new HttpHeaders();
//headers.setContentType(MediaType.APPLICATION_JSON);
//headers.setBearerAuth(apiKey);
//
//Map<String, Object> message = Map.of("role", "user", "content", prompt);
//Map<String, Object> body = Map.of(
//  "model",       model,
//  "messages",    List.of(message),
//  "temperature", 0.1       // low temp = consistent, deterministic output
//);
//
//HttpEntity<Map<String, Object>> req = new HttpEntity<>(body, headers);
//
//// DEBUG 1 — check what is being sent to OpenAI
//System.out.println("Calling OpenAI with model: " + model);
//System.out.println("API Key starts with: " + (apiKey != null ? apiKey.substring(0, 7) : "NULL"));
//
//
//ResponseEntity<String> res = restTemplate.postForEntity(apiUrl, req, String.class);
//
//
//// DEBUG 2 — check raw OpenAI response
//System.out.println("OpenAI HTTP Status: " + res.getStatusCode());
//System.out.println("OpenAI Raw Response: " + res.getBody());
//
//
//// Parse the OpenAI response envelope and extract the content string
//JsonNode root = mapper.readTree(res.getBody());
//String content = root.path("choices").get(0)
//      .path("message").path("content").asText();
//
////DEBUG 3 — check extracted content
//System.out.println("Extracted LLM content: " + content);
//
//return content;
//
//}


//private String callLlm(String prompt) throws Exception {
//HttpHeaders headers = new HttpHeaders();
//headers.setContentType(MediaType.APPLICATION_JSON);
//headers.setBearerAuth(apiKey);
//
//// Message map
//Map<String, Object> message = new HashMap<>();
//message.put("role", "user");
//message.put("content", prompt);
//
//// Request body map — use HashMap instead of Map.of()
//Map<String, Object> body = new HashMap<>();
//body.put("model", model);
//body.put("messages", List.of(message));
//body.put("temperature", 0.1);
//
//HttpEntity<Map<String, Object>> req = new HttpEntity<>(body, headers);
//
//System.out.println("Calling OpenAI with model: " + model);
//System.out.println("API Key starts with: " + (apiKey != null ? apiKey.substring(0, 7) : "NULL"));
//
//ResponseEntity<String> res = restTemplate.postForEntity(apiUrl, req, String.class);
//
//System.out.println("OpenAI HTTP Status: " + res.getStatusCode());
//System.out.println("OpenAI Raw Response: " + res.getBody());
//
//JsonNode root = mapper.readTree(res.getBody());
//String content = root.path("choices").get(0)
//                   .path("message").path("content").asText();
//
//System.out.println("Extracted LLM content: " + content);
//
//return content;
//}
