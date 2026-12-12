package com.springai.agentclient.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
public class InformationController {

    private final ChatClient chatClient;

    public InformationController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("info")
    public String getInformation(@RequestParam String message) {
        return
                chatClient.prompt()
                        .user(message)
                        .call()
                        .content();
    }
}
