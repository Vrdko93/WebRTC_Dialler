package com.synergisticit.transcript;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import com.synergisticit.analytics.AnalysisResult;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TranscriptService {

    private final TranscriptRepository transcriptRepository;
    
    public TranscriptEntity saveTranscript(Long callId, String speaker, String text, AnalysisResult result) {

        TranscriptEntity t = new TranscriptEntity();

        t.setCallId(callId);
        t.setSpeaker(speaker);
        t.setText(text);
        t.setTimestamp(LocalDateTime.now());

        t.setGreeting(result.isGreetingDetected());
        t.setIntent(result.getIntent().toString());
        t.setConfidence(result.getConfidence());

        TranscriptEntity savedTranscript = transcriptRepository.save(t);

//        messagingTemplate.convertAndSend(
//                "/topic/transcripts/" + callId,
//                new TranscriptEvent(
//                        callId,
//                        speaker,
//                        text));

        return savedTranscript;
    }

    public TranscriptEntity getTranscript(Long callId) {

        return transcriptRepository.findByCallId(callId);
    }
}
