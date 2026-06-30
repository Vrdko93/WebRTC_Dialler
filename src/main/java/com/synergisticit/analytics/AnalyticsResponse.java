package com.synergisticit.analytics;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class AnalyticsResponse {

    private long totalCalls;

    private double averageCallDuration;

    private double greetingRate;

    private String topIntent;
}
