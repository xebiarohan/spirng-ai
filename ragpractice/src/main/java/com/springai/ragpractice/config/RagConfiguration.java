package com.springai.ragpractice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RagConfiguration {

    @Bean
    RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(VectorStore vectorStore) {
        return RetrievalAugmentationAdvisor.builder()
                .documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(3)
                                .similarityThreshold(0.6)
                                .build()
                ).build();
    }


    @Bean
    public ChatClient ragConfig(ChatClient.Builder builder, RetrievalAugmentationAdvisor retrievalAugmentationAdvisor) {
        return builder
                .defaultAdvisors(retrievalAugmentationAdvisor)
                .build();
    }
}
