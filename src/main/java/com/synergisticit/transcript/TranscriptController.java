package com.synergisticit.transcript;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class TranscriptController {

    private final TranscriptService transcriptService;

    @GetMapping("/{id}/transcript")
    public List<TranscriptEntity> getTranscript(@PathVariable Long id) {

        return transcriptService.getTranscript(id);
    }
    
    @PostMapping("/{callId}/transcript/test")
    public void addTestTranscript(@PathVariable Long callId) {

        transcriptService.saveTranscript(callId, "Caller", "Hello, I need help with my account.");
    }
}
