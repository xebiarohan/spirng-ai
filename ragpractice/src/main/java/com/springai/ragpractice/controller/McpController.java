package com.springai.ragpractice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class McpController {

    private final ChatClient chatClient;

    public McpController(ChatClient.Builder builder, ToolCallbackProvider toolCallbackProvider) {
        this.chatClient = builder
                .defaultTools(toolCallbackProvider)
                .defaultAdvisors(new SimpleLoggerAdvisor()).build();
    }


    @GetMapping("/details")
    public String getDetails(@RequestParam("message") String message) {
        return this.chatClient
                .prompt()
                .system("""
                        Return the reesponse max of 100 characters
                        """)
                .user(message)
                .call()
                .content();
    }

}
