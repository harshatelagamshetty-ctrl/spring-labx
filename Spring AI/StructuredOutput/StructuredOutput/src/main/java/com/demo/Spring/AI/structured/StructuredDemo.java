package com.demo.Spring.AI.structured;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StructuredDemo {
    public ChatClient chatClient;
    public StructuredDemo(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    @GetMapping("/structured")
    public CourseSummary structured(@RequestParam String topic) {
        return chatClient.prompt("""
                Create a course summary for a beginner-friendly course on "%s".
                Include a title, the difficulty level, a list of 4-6 learning objectives,
                and the estimated number of hours to complete the course is 50 hours.
                """.formatted(topic))
                .call()
                .entity(CourseSummary.class);
    }
}
