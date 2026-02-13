package com.threatintel.shared.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CveResponseDto {

    private String cveId;
    private String description;
    private LocalDateTime publishedDate;
    private Double baseScore;
    private Double riskScore;
    private String severity;
}
