package com.springai.ragpractice.config;

import com.springai.ragpractice.customadvisors.UppercaseAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomAdvisorConfiguration {

    @Bean
    public ChatClient advisorChatClient(ChatClient.Builder builder) {
        return builder
                .defaultAdvisors(new UppercaseAdvisor())
                .build();
    }
}
