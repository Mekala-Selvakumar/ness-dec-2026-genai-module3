package com.learn.springai.client;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;
@Service
public class GenAIClient {

  private final WebClient webClient;

  @Value("${openai.api.key}")
  private String apiKey;

  @Value("${openai.url}")
  private String apiUrl;

  @Value("${openai.model}")
  private String model;

  public GenAIClient(WebClient webClient) {
      this.webClient = webClient;
  }

public Mono<String> analyzeFeedback(String feedback) {

    String prompt = "Analyze the following customer feedback and respond ONLY in JSON format " +
        "with no extra text or markdown. Use this structure: " +
        "{\"sentiment\": \"\", \"issue\": \"\", \"suggestion\": \"\"}. " +
        "Feedback: " + feedback;

    Map<String, Object> requestBody = Map.of(
        "model", model,
        "messages", List.of(
            Map.of("role", "user", "content", prompt)
        )
    );

    return webClient.post()
            .uri(apiUrl)
            .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
            .contentType(MediaType.APPLICATION_JSON)   // use contentType() not header()
            .bodyValue(requestBody)
            .retrieve()
            .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                clientResponse -> clientResponse.bodyToMono(String.class)
                    .map(err -> new RuntimeException("OpenAI error: " + err))
            )
            .bodyToMono(String.class);
}

}
//@Service
//public class GenAIClient {
//
//    private final WebClient webClient;
//
//    @Value("${openai.api.key}")
//    private String apiKey;
//
//    @Value("${openai.url}")
//    private String apiUrl;
//
//    @Value("${openai.model}")
//    private String model;
//
//    public GenAIClient(WebClient webClient) {
//        this.webClient = webClient;
//    }
//
//    public Mono<String> analyzeFeedback(String feedback) {
//        String prompt = """
//            Analyze the following customer feedback and respond ONLY in JSON format:
//            {
//              "sentiment": "",
//              "issue": "",
//              "suggestion": ""
//            }
//            Feedback: %s
//            """.formatted(feedback);
//
//        String body = """
//            {
//              "model": "%s",
//              "messages": [
//                {"role": "user", "content": "%s"}
//              ]
//            }
//            """.formatted(model, prompt.replace("\"", "\\\""));
//        
// 
//
//
//        return webClient.post()
//                .uri(apiUrl)
//                .header(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
//                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .bodyValue(body)
//                .retrieve()
//                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
//                        clientResponse -> clientResponse.bodyToMono(String.class)
//                            .map(errorBody -> {
//                                System.err.println("OpenAI error response: " + errorBody); // <-- see real reason
//                                return new RuntimeException("OpenAI API error: " + errorBody);
//                            })
// )
//                .bodyToMono(String.class);  // No .block() !
//    }
//}

