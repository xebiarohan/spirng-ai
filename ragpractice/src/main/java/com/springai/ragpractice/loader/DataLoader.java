package com.springai.ragpractice.loader;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class DataLoader {

    private final VectorStore vectorStore;

    private DataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadData() {
        List<String> sentences = List.of(
                "Java is used for building scalable enterprise applications.",
                "Docker packages applications into lightweight containers."
                );

        List<Document> list = sentences
                .stream()
                .map(Document::new)
                .toList();

        vectorStore.add(list);
    }
}
