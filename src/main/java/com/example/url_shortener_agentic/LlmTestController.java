package com.example.url_shortener_agentic;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LlmTestController {

    private final ChatClient chatClient;

    public LlmTestController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/api/llm-test")
    public String testLlm() {

        return chatClient.prompt()
                .user("Explain what a URL shortener does in one sentence.")
                .call()
                .content();
    }
}