package com.aishwarya.mcp_server.service;

import com.aishwarya.mcp_server.client.LoanRuleEngineClient;
import com.aishwarya.mcp_server.dto.ApplicationResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ApplicationQueryService {

    private final LoanRuleEngineClient client;

    public ApplicationResponse getApplication(String id) {
        return client.getApplication(id);
    }

}

