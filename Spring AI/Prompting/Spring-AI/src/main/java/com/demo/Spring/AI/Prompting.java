package com.demo.Spring.AI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class Prompting {

    @Value("classpath:/prompts/recipe.st")
    public Resource resource;

    public ChatClient chatClient;

    public Prompting(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // SystemMessage and UserMessage to Create a Structured Prompt
    @GetMapping("/advisor")
    public String advisor() {
        Message systemMessage=new SystemMessage("You are an expert Java programming tutor. Explain concepts " +
                "clearly with simple examples and proper code.");
        Message userMessage=new UserMessage("Explain the concept of Dependency Injection in Spring Boot.");
        Prompt prompt=new Prompt(List.of(systemMessage,userMessage));
        return chatClient.prompt(prompt)
                .call()
                .content();
    }

    // prompting using external prompt file
    @GetMapping("/external-prompt-file")
    public String externalPromptFile(@RequestParam String ingredient) {
        PromptTemplate promptTemplate=new PromptTemplate(resource);
        Prompt prompt=promptTemplate.create(
                Map.of("ingredient", ingredient)
        );
        return chatClient.prompt(prompt)
                .call()
                .content();
    }
}