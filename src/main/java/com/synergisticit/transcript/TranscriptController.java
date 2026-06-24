package com.synergisticit.transcript;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class TranscriptController {

    private final TranscriptService transcriptService;
    private final SpeechToTextService speechToTextService;

    @GetMapping("/{id}/transcript")
    public List<TranscriptEntity> getTranscript(@PathVariable Long id) {

        return transcriptService.getTranscript(id);
    }
    
    @PostMapping("/{callId}/transcribe")
    public ResponseEntity<Void> transcribe(@PathVariable Long callId, @RequestParam MultipartFile audio) {

        String text = speechToTextService.transcribe(audio);

        transcriptService.saveTranscript(callId, "Caller", text);

        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{callId}/transcript/test")
    public void addTestTranscript(@PathVariable Long callId) {

        transcriptService.saveTranscript(callId, "Caller", "Hello, I need help with my account.");
    }
}
