package com.aishwarya.ai_gateway.controller;

import com.aishwarya.ai_gateway.dto.ChatRequest;
import com.aishwarya.ai_gateway.dto.ChatResponse;
import com.aishwarya.ai_gateway.service.AssistantService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/assistant")
public class AssistantController {
    private final AssistantService assistantService;

    public AssistantController(AssistantService assistantService) {
        this.assistantService = assistantService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request){
        return assistantService.getResponse(request);
    }

}
