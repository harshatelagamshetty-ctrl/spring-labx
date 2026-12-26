package com.Spring.AI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TechAdvisorController {
    public ChatClient chatClient;

    public TechAdvisorController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/advisor")
    public String advisor() {
        return chatClient.prompt()
                .user("Explain DSA(data structures and algorithms) in flowchart form") // PROMPT
                .call()// SEND TO THE MODEL
                .content();// READING THE RESPONSE
    }
}
