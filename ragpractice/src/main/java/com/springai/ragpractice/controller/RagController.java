package com.springai.ragpractice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api")
public class RagController {

    public final ChatClient chatClient;
    public final VectorStore vectorStore;

    public RagController(@Qualifier("ragConfig") ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

//    @GetMapping("/chat")
//    public String ask(@RequestParam String message) {
//
//        SearchRequest request = SearchRequest.builder()
//                .query(message)
//                .topK(2)
//                .build();
//
//        List<Document> documents = vectorStore.similaritySearch(request);
//
//        String data = documents.stream()
//                .map(Document::getText)
//                .collect(Collectors.joining(System.lineSeparator()));
//
//        String content = this.chatClient
//                .prompt()
//                .system("""
//                        You are a helpful assistant.
//                        Answer the user's question using the provided context.
//                        If the answer cannot be found in the context, say you don't know.
//                        Reply in max 20 words.
//                        """)
//                .user(user -> user
//                        .text("""
//                                Context:
//                                {data}
//
//                                User question:
//                                {message}
//                                """)
//                        .param("data", data)
//                        .param("message", message))
//                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, 1))
//                .call()
//                .content();
//
//        return content;
//    }

    @GetMapping("/chat")
    public String ask(@RequestParam String message) {


        String content = this.chatClient
                .prompt()
                .system("""
                        You are a helpful assistant.
                        Answer the user's question using the provided context.
                        If the answer cannot be found in the context, say you don't know.
                        Reply in max 20 words.
                        """)
                .user(message)
                .advisors(advisorSpec -> advisorSpec.param(CONVERSATION_ID, 1))
                .call()
                .content();

        return content;
    }

}
