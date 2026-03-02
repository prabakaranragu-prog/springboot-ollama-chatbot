package com.prabakaran.chatbot.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class OllamaService {

    private final WebClient webClient;

    public OllamaService(WebClient.Builder builder) {
        this.webClient = builder
                .baseUrl("http://localhost:11434")
                .build();
    }

    public String chat(String message) {

        Map<String, Object> request = Map.of(
                "model", "qwen2.5:7b",
                "prompt", "You are SAI, a professional AI assistant. Always reply ONLY in English. Never reply in Tamil or any other language. Keep answers short and clear.\n\nUser: " + message,
                "stream", false,
                "options", Map.of(
                        "num_predict", 150
                )
        );

        return webClient.post()
                .uri("/api/generate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> response.get("response").toString())
                .block();
    }
}