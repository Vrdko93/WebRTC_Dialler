package com.synergisticit.analytics;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AnalysisResult {

    private boolean greetingDetected;
    private IntentType intent;
    private double confidence;
    private String summary;
    private String nextBestAction;
}
