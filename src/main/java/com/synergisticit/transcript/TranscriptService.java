package com.synergisticit.transcript;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TranscriptService {

    private final TranscriptRepository transcriptRepository;
    private final SimpMessagingTemplate messagingTemplate;
    
    public TranscriptEntity saveTranscript(Long callId, String speaker, String text) {

        TranscriptEntity t = new TranscriptEntity();

        t.setCallId(callId);
        t.setSpeaker(speaker);
        t.setText(text);
        t.setTimestamp(LocalDateTime.now());

        TranscriptEntity savedTranscript =  transcriptRepository.save(t);
        
        TranscriptEvent event = new TranscriptEvent(callId, speaker, text);
        
        messagingTemplate.convertAndSend(
                "/topic/transcripts/" + callId,
                event);
        
        return savedTranscript;
    }

    public List<TranscriptEntity> getTranscript(Long callId) {

        return transcriptRepository.findByCallIdOrderByTimestampAsc(callId);
    }
}
