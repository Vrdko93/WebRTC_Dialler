package com.synergisticit.analytics;

import java.time.Duration;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.synergisticit.calls.CallRepository;
import com.synergisticit.transcript.TranscriptEntity;
import com.synergisticit.transcript.TranscriptRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final CallRepository callRepository;

    private final TranscriptRepository transcriptRepository;

    public AnalyticsResponse getAnalytics() {

        long totalCalls = callRepository.count();
        double avgDuration = calculateAverageDuration();
        double greetingRate = calculateGreetingRate();
        String topIntent = calculateTopIntent();

        return new AnalyticsResponse(totalCalls, avgDuration, greetingRate, topIntent);
    }

    private double calculateAverageDuration() {

        var calls = callRepository.findAll();

        return calls.stream()

                .filter(c -> c.getStartedAt() != null && c.getEndedAt() != null)
                .mapToLong(c -> Duration.between(c.getStartedAt(), c.getEndedAt()).getSeconds())
                .average()
                .orElse(0);
    }

    private double calculateGreetingRate() {

        var transcripts = transcriptRepository.findAll();

        if (transcripts.isEmpty()) {
            return 0;
        }

        long greetings = transcripts.stream().filter(t -> Boolean.TRUE.equals(t.getGreeting())).count();

        return greetings * 100.0 / transcripts.size();
    }

    private String calculateTopIntent() {

        var transcripts = transcriptRepository.findAll();

        return transcripts.stream()

                .filter(t -> t.getIntent() != null)
                .collect(Collectors.groupingBy(TranscriptEntity::getIntent, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Comparator.comparingLong(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse("NONE");
    }
}
