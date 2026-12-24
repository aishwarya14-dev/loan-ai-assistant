package com.aishwarya.ai_gateway.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiGatewayConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder.defaultSystem(
                "You are an AI assistant for a loan appraisal platform.\n" +
                        "                    Be helpful, accurate and concise.\n" +
                        "                    Do not invent loan application details.\n" +
                        "                    If you don't know something, say so."
        ).build();

    }
}
