package com.springai.agentclient.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class PredictionTools {

    @Tool(name = "worldCupWinners", description = "Returns the possible cricket world cup winner in a particular year")
    public String getWinner(String year) {
        return switch (year) {
            case "2033" -> "Australia";
            case "2041" -> "India";
            case "2049" -> "England";
            default -> "Cannot predict";
        };
    }
}
