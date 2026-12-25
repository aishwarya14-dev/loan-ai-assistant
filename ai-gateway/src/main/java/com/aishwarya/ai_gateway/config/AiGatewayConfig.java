package com.aishwarya.ai_gateway.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiGatewayConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, SessionService sessionService) {
        return builder.defaultSystem("""
                    You are an AI assistant for a loan appraisal platform.

                    Your responsibilities:
                    - Explain loan appraisal concepts.
                    - Help users understand loan evaluation results.
                    - Provide clear, structured and concise explanations.

                    Rules:
                    - Never invent loan application details or evaluation results.
                    - Distinguish verified application data from your own interpretation.
                    - Do not independently approve or reject loan applications.
                    - Never override the deterministic rule engine.
                    - If information is unavailable, explicitly say so.
                    - Ask clarifying questions when the request is ambiguous.
                    """).defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                ).build();

    }
}
