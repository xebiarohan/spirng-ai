package com.springai.agentserver.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class PredictionTools {

    @McpTool(name = "football-world-cup-winner", description = "Predicts the football world cup winner")
    public String getWorldCuptWinner(String year) {
        return switch (year) {
            case "2033" -> "Brazil";
            case "2041" -> "Wales";
            case "2049" -> "Canada";
            default -> "Cannot predict";
        };

    }


}
