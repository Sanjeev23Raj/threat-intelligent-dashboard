package com.threatintel.risk.scoring;

import org.springframework.stereotype.Component;

@Component
public class SeverityMapper {
    public String mapScoreToSeverity(Double score) {
        return "LOW";
    }
}
