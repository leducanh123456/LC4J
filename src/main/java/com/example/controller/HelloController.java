package com.example.controller;

import dev.langchain4j.model.chat.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final ChatModel chatModel;
    public HelloController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }
    @GetMapping("/chat")
    String chat(@RequestParam("q") String question) {
        return chatModel.chat(question);
    }
}
