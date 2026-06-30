package com.synergisticit.transcript;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.synergisticit.analytics.AiAnalysisService;
import com.synergisticit.analytics.AnalysisResult;
import com.synergisticit.analytics.OpenAiClient;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class TranscriptController {

    private final TranscriptService transcriptService;
    private final AiAnalysisService aiAnalysisService;
    private final OpenAiClient openAiClient;

    @GetMapping("/{id}/transcript")
    public TranscriptEntity getTranscript(@PathVariable Long id) {

        return transcriptService.getTranscript(id);
    }
      
    @PostMapping("/{id}/transcript")
    public ResponseEntity<AnalysisResult> saveTranscript(@PathVariable Long id, @RequestBody TranscriptRequest request) {

        AnalysisResult result = aiAnalysisService.analyze(request.getTranscript());

        transcriptService.saveTranscript(id, "customer", request.getTranscript(), result);

        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/transcript/test/openai")
    public String testOpenAi() {

        return openAiClient.chat("Say hello in one sentence.");
    }
    
//  @PostMapping("/{callId}/transcript/test")
//  public void addTestTranscript(@PathVariable Long callId) {
//
//      transcriptService.saveTranscript(callId, "Caller", "Hello, I need help with my account.");
//  }
    
//  @PostMapping("/{callId}/transcribe")
//  public ResponseEntity<Void> transcribe(@PathVariable Long callId, @RequestParam MultipartFile audio) {
//
//      String text = speechToTextService.transcribe(audio);
//
//      transcriptService.saveTranscript(callId, "Caller", text);
//
//      return ResponseEntity.ok().build();
//  }
}
