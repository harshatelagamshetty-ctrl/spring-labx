package com.demo.Spring.AI.streaming;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class StreamingDemo {
    public ChatClient chatClient;
    public StreamingDemo(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @GetMapping("/streamed")
    public Flux<String> structured(@RequestParam String topic) {
        return chatClient.prompt("Explain "+topic+"in one very big paragraph")
                .stream()
                .content();
    }
}