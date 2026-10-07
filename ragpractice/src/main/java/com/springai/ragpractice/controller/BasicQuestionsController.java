package com.springai.ragpractice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api")
public class BasicQuestionsController {

    public final ChatClient chatClient;

    public BasicQuestionsController(@Qualifier("advisorChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/query")
    public String queryHandler(@RequestParam String message, @RequestHeader String id) {
        return chatClient
                .prompt()
                .user(message)
                .system("""
                        Return the answer in max of 10 words
                        """)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, id))
                .call()
                .content();
    }
}
