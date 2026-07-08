package com.synergisticit.calls;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.synergisticit.user.UserEntity;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/calls")
@RequiredArgsConstructor
public class CallController {

    private final CallService callService;

    @PostMapping
    public CallEntity createCall(Authentication authentication) {

        UserEntity user = (UserEntity) authentication.getPrincipal();

        return callService.createCall(user.getTenantId());
    }

    @PostMapping("/{id}/answer")
    public CallEntity answerCall(@PathVariable Long id) {

        return callService.answerCall(id);
    }

    @PostMapping("/{id}/hangup")
    public CallEntity hangupCall(@PathVariable Long id) {

        return callService.hangupCall(id);
    }

    @GetMapping("/{id}")
    public CallEntity getCall(@PathVariable Long id) {

        return callService.getCall(id);
    }
    
    @GetMapping
    public List<CallEntity> getAllCalls() {
    	
        return callService.getAllCalls();
    }
    
    @GetMapping("/{id}/calldetails")
    public CallDetails getCallDetails(@PathVariable Long id) {
    	
    	return callService.getCallAndTranscript(id);
    }
    
    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> exportPdf(@PathVariable Long id) {

        CallDetails call = callService.getCallAndTranscript(id);

        byte[] pdf = callService.generateCallReport(call);

        return ResponseEntity.ok()

            .header(
                HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=call-report.pdf")

            .contentType(
                MediaType.APPLICATION_PDF)

            .body(pdf);
    }
}
