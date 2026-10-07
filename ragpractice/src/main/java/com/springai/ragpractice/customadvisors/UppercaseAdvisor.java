package com.springai.ragpractice.customadvisors;

import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisor;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisor;
import org.springframework.ai.chat.client.advisor.api.StreamAdvisorChain;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import reactor.core.publisher.Flux;

import java.util.List;

public class UppercaseAdvisor implements CallAdvisor, StreamAdvisor {
    @Override
    public ChatClientResponse adviseCall(ChatClientRequest chatClientRequest, CallAdvisorChain callAdvisorChain) {
        ChatClientResponse chatClientResponse = callAdvisorChain.nextCall(chatClientRequest);
        Generation result = chatClientResponse.chatResponse().getResult();
        if(null != result) {
            String text = result.getOutput().getText();
            System.out.println("From Uppercase Advisor");
            System.out.println(text);

            String updatedText = text.toUpperCase();
            AssistantMessage assistantMessage = new AssistantMessage(updatedText);
            Generation generation = new Generation(assistantMessage);
            ChatResponse chatResponse = new ChatResponse(List.of(generation));
            return new ChatClientResponse(
                    chatResponse,
                    chatClientResponse.context()
            );
            //ChatResponse(List<Generation> generations, ChatResponseMetadata chatResponseMetadata)

        }

        return chatClientResponse;
    }

    @Override
    public Flux<ChatClientResponse> adviseStream(ChatClientRequest chatClientRequest, StreamAdvisorChain streamAdvisorChain) {
        return streamAdvisorChain.nextStream(chatClientRequest);
    }

    @Override
    public String getName() {
        return "UppercaseAdvisor";
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
