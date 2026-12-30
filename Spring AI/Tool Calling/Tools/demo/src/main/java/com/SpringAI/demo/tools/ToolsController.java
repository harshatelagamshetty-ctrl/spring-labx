package com.SpringAI.demo.tools;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.function.Consumer;

@RestController
@RequestMapping("/api/tools")
public class ToolsController {
    private final ChatClient chatClient;
    private final DateTimeTools dateTimeTools;
    public ToolsController(ChatClient.Builder builder,
                           DateTimeTools dateTimeTools) {
        this.chatClient = builder.build();
        this.dateTimeTools = dateTimeTools;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) {
        return chatClient.prompt()
                .user(question)
                .tools(dateTimeTools)
                .call()
                .content();
    }
}