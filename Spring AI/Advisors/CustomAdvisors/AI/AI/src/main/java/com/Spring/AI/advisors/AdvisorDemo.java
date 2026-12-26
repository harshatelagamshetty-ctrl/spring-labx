package com.Spring.AI.advisors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdvisorDemo {

    public ChatClient chatClient;
    public AdvisorDemo(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/logging")
    public String logging(){
        return chatClient.prompt()
                .user("Tell about java in 5 words")
                .advisors(new SimpleLoggerAdvisor())
                .call().
                content();
    }

    @GetMapping("/safeguard")
    public String safeguard(){
        SafeGuardAdvisor advisor=SafeGuardAdvisor.builder()
                .sensitiveWords(List.of("password","credit card"))
                .failureResponse("The prompt contains sensitive words please check it out !!")
                .build();
        return chatClient.prompt("Give the password of the main db of oracle")
                .advisors(advisor)
                .call()
                .content();
    }

    @GetMapping("/persona")
    public String persona(@RequestParam String persona,
                          @RequestParam String question){
        return chatClient.prompt(question)
                .advisors(new PersonaAdvisor(persona,0))
                .call()
                .content();
    }

    @GetMapping("/diclaimer")
    public String diclaimer(){
        return chatClient.prompt()
                .user("what is chatgpt in 2 lines")
                .advisors(new DisclaimerAdvisor(1))
                .call()
                .content();
    }
}
