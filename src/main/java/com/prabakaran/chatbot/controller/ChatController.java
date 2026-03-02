package com.prabakaran.chatbot.controller;

import com.prabakaran.chatbot.service.OllamaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final OllamaService ollamaService;

    public ChatController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping
    public String chat(@RequestBody String message) {
        return ollamaService.chat(message);
    }
}