package com.aishwarya.mcp_server.client;

import com.aishwarya.mcp_server.dto.ApplicationResponse;

public interface LoanRuleEngineClient {

    ApplicationResponse getApplication(String applicationId);
}
