package com.aishwarya.ai_gateway.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(@NotBlank String message,String conversationId) {

}
