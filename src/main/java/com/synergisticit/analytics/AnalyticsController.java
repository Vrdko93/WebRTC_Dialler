package com.synergisticit.analytics;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.synergisticit.calls.DailyCallCount;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/api/analytics")
    public AnalyticsResponse getAnalytics() {

        return analyticsService.getAnalytics();
    }
    
    @GetMapping("/api/intent-breakdown")
    public List<IntentCount> getIntentBreakdown() {

        return analyticsService.getIntentBreakdown();
    }
    
    @GetMapping("/api/calls-per-day")
    public List<DailyCallCount> getCallsPerDay() {

        return analyticsService.getCallsPerDay();
    }
    
    @GetMapping("/api/duration-by-intent")
    public List<IntentDuration> getAverageDurationByIntent() {

        return analyticsService.getAverageDurationByIntent();
    }
}
