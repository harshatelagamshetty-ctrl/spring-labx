package com.SpringAI.demo.memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PersistentChatMemoryDemo {

    private final ChatClient chatClient;
    public ChatMemory chatMemory;
    private final ChatMemoryRepository chatMemoryRepository;
    public PersistentChatMemoryDemo(ChatClient.Builder builder
                                    , ChatMemory chatMemory,
                                    ChatMemoryRepository chatMemoryRepository, ChatMemoryRepository chatMemoryRepository1) {
        this.chatClient = builder.build();
        this.chatMemory=MessageWindowChatMemory.builder()
                .chatMemoryRepository(chatMemoryRepository)
                .maxMessages(10)
                .build();
        this.chatMemoryRepository = chatMemoryRepository1;
    }
    @GetMapping("/persistent-first")
    public String first(@RequestParam String conversationId,
                        @RequestParam String question){
        return chatClient.prompt()
                .user(question)
                .advisors(a->
                        a.advisors(MessageChatMemoryAdvisor.builder(this.chatMemory).build())
                                .param(ChatMemory.CONVERSATION_ID,conversationId))
                .call()
                .content();
    }

    @GetMapping("/conversations")
    public List<String> getAllConversations(){
        return chatMemoryRepository.findConversationIds();
    }

    @GetMapping("/conversations/{conversationId}")
    public List<ChatMessageView> getConversations(@PathVariable String conversationId){
        List<Message> messages= chatMemoryRepository.findByConversationId(conversationId);
        List<ChatMessageView> chatMessageViews=new ArrayList<>();
        for(Message message:messages){
            chatMessageViews.add(new ChatMessageView(message));
        }
        return chatMessageViews;
    }

    @DeleteMapping("/conversations/{conversationId}")
    public ResponseEntity<String> deleteConversation(@PathVariable String conversationId){
        chatMemoryRepository.deleteByConversationId(conversationId);
        return ResponseEntity.ok().build();
    }

}
