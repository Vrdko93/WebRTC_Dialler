package com.synergisticit.calls;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CallDetails {

    private Long id;
    private String status;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private long durationSeconds;
    
    private String transcript;
    private String intent;
    private boolean greetingDetected;
    private double confidence;
    private String summary;
    private String nextBestAction;
}
