package com.amyndev.analyticsservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AnalyticsController {

    @GetMapping("/analytics")
    public Map<String, String> analytics() {
        return Map.of("message", "Check Logs for Real-time Stream Analytics");
    }
}
