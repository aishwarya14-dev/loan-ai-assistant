package com.aishwarya.mcp_server.dto;

import java.math.BigDecimal;

public record ApplicationResponse(
        String loanId,
        String userId,
        String loanType,
        String status,
        BigDecimal amount
) {

}
