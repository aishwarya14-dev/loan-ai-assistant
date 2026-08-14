package com.aishwarya.mcp_server.tools;

import com.aishwarya.mcp_server.dto.ApplicationResponse;
import com.aishwarya.mcp_server.service.ApplicationQueryService;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ApplicationTools {

    private final ApplicationQueryService applicationQueryService;

    @Tool(
            description = "Retrieve loan application details"
    )
    public ApplicationResponse getApplication(String applicationId) {
        return applicationQueryService.getApplication(applicationId);
    }

}