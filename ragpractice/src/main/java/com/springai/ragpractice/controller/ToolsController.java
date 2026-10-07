package com.springai.ragpractice.controller;

import com.springai.ragpractice.tools.TimeTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api")
public class ToolsController {

    public final ChatClient chatClient;

    public final TimeTools timeTools;

    public ToolsController(@Qualifier("getToolsChatClient")ChatClient chatClient, TimeTools timeTools) {
        this.chatClient = chatClient;
        this.timeTools = timeTools;
    }

    @GetMapping("/information")
    public String getInformation(@RequestParam() String message) {
        return chatClient
                .prompt()
                .tools(timeTools)
                .system("""
                        Give response in maximum of 50 words,
                        """)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, 1))
                .user(message)
                .call()
                .content();
    }
}
