package com.synergisticit.analytics;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AnalysisResult {

    private boolean greetingDetected;
    private IntentType intent;
    private double confidence;
}
