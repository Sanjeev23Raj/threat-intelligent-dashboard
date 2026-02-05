package com.threatintel.ingestion.scheduler;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class FetchScheduler {
    
    @Scheduled(cron = "0 0 * * * *") // Hourly
    public void scheduleFetch() {
        // Call CveIngestionService
    }
}
