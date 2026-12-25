package com.aishwarya.ai_gateway.service;

import com.aishwarya.ai_gateway.dto.ChatRequest;
import com.aishwarya.ai_gateway.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AssistantService {
    private final ChatClient chatClient;

    public AssistantService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponse getResponse(ChatRequest chatRequest){
        String conversationId =
                chatRequest.conversationId() == null
                        ? UUID.randomUUID().toString()
                        : chatRequest.conversationId();

        String response = chatClient.prompt()
                .user(chatRequest.message())
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();

        return new ChatResponse(conversationId, response);
    }

}
