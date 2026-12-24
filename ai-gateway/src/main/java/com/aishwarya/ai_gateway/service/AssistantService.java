package com.aishwarya.ai_gateway.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {
    private final ChatClient chatClient;

    public AssistantService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String getResponse(String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

}
