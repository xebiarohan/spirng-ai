package com.springai.SessionManagementPractice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.ChatModelSummarizer;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfiguration {

    @Bean
    public SessionRepository sessionRepository() {
        return InMemorySessionRepository.builder().build();
    }

    @Bean
    public SessionService sessionService(SessionRepository sessionRepository) {
        return DefaultSessionService.builder()
                .sessionRepository(sessionRepository)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatModel chatModel, SessionService sessionService) {
        return ChatClient.builder(chatModel)
                .defaultAdvisors(SessionAdvisors.builder(sessionService)
                        .compaction(
                                new TurnCountTrigger(20),
                                WindowCompactionStrategy.builder().lastTurns(10)
                                        .summarizer(ChatModelSummarizer.builder(chatModel).build()).build()
                        )
                        .build()
                )
                .build();
    }
}
