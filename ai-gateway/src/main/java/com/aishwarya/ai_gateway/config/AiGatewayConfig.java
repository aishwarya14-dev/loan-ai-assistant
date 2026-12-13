package com.aishwarya.ai_gateway.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiGatewayConfig {
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();

    }
}
