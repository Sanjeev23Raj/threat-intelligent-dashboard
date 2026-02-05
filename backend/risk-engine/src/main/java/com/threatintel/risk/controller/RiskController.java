package com.threatintel.risk.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/risk")
public class RiskController {
    
    @PostMapping("/score")
    public String calculateScore() {
        return "Score calculated";
    }
}
