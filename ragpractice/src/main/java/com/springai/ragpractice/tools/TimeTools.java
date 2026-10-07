package com.springai.ragpractice.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TimeTools {

    @Tool(description = "returns the current time value")
    public String getCurrentTime() {
        return LocalDateTime.now().toString();
    }
}
