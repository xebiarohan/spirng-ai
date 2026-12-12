package com.springai.agentclient.configuration;

import com.springai.agentclient.tools.PredictionTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CustomChatClient {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, PredictionTools recordsTools) {
        return builder
                .defaultSystem("""
                        Return response in max of 100 tokens.
                        Dont add extra text to the response of a tool.
                        """)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultTools(recordsTools)
                .build();
    }

}
