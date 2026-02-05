package com.threatintel.shared.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "cve_records")
@Data
public class CveRecord {
    @Id
    private String id; // CVE-XXXX-XXXX
    
    private String description;
    private LocalDateTime publishedDate;
    private LocalDateTime lastModifiedDate;
    private Double baseScore;
    
    // Risk Engine calculated fields
    private Double riskScore;
    private String severity;
}
