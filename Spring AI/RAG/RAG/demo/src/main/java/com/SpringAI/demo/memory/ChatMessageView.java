package com.SpringAI.demo.memory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.chat.messages.Message;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChatMessageView {
    public String role;
    public String content;

    public ChatMessageView(Message message){
        this.role=message.getMessageType().getValue();
        this.content= message.getText();
    }
}
