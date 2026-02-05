package com.threatintel.analytics.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @GetMapping("/summary")
    public String getSummary() {
        return "Summary stats";
    }

    @GetMapping("/trends")
    public String getTrends() {
        return "Trend data";
    }
}
