package com.threatintel.shared.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "cve_records")
@Data
public class CveRecord {

    @Id
    @Column(name = "cve_id", length = 20)
    private String cveId;   // CVE-XXXX-XXXX

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime publishedDate;
    private LocalDateTime lastModifiedDate;

    private Double baseScore;   // CVSS base score

    // Risk Engine calculated fields
    private Double riskScore;
    private String severity;
}
