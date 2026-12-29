package com.SpringAI.demo.memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatMemoryDemo {
    private final ChatClient  chatClient;
    public ChatMemoryDemo(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    ChatMemory memory= MessageWindowChatMemory.builder()
            .chatMemoryRepository(new InMemoryChatMemoryRepository())
            .maxMessages(10)
            .build();
    @GetMapping("/first")
    public String first(@RequestParam String conversationId,
                        @RequestParam String question){
        return chatClient.prompt()
                .user(question)
                .advisors(a->
                        a.advisors(MessageChatMemoryAdvisor.builder(memory).build())
                                .param(ChatMemory.CONVERSATION_ID,conversationId))
                .call()
                .content();
    }
}
