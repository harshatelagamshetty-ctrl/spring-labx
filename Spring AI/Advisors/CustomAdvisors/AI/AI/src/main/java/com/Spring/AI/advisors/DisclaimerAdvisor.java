package com.Spring.AI.advisors;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.AdvisorChain;
import org.springframework.ai.chat.client.advisor.api.BaseAdvisor;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;

import java.util.List;
import java.util.Objects;

public class DisclaimerAdvisor implements BaseAdvisor {

    private static String DISCLAIMER= """
                This response is ai-generated..may contain inaccuracies!!
            """;
    int order;
    DisclaimerAdvisor(int order) {
        this.order = order;
    }

    @Override
    public ChatClientRequest before(ChatClientRequest chatClientRequest, AdvisorChain advisorChain) {
        return chatClientRequest;
    }

    @Override
    public ChatClientResponse after(ChatClientResponse chatClientResponse, AdvisorChain advisorChain) {
       if(chatClientResponse.chatResponse()==null) return chatClientResponse;
       AssistantMessage original=chatClientResponse
               .chatResponse()
               .getResult()
               .getOutput();
       AssistantMessage modified=new AssistantMessage(original.getText()+DISCLAIMER);
       Generation generation=new Generation(modified);
       ChatResponse chatResponse=ChatResponse.builder()
               .generations(List.of(generation))
               .build();
       return chatClientResponse.mutate()
               .chatResponse(chatResponse)
               .build();
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
