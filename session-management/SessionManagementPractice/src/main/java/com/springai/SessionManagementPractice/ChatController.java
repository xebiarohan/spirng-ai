package com.springai.SessionManagementPractice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/ask")
    public String getInfo(@RequestParam String message) {
        return chatClient
                .prompt()
                .user(message)
                .system("""
                        Return response in max of 100 words
                        """)
                .advisors(SessionAdvisors.session("user-101"))
                .call()
                .content();

    }
}
