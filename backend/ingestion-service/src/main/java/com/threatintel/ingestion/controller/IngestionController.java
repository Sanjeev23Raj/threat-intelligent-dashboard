package com.threatintel.ingestion.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ingest")
public class IngestionController {

    @PostMapping("/trigger")
    public String triggerIngestion() {
        return "Ingestion triggered";
    }

    @GetMapping("/status")
    public String getStatus() {
        return "Idle";
    }
}
