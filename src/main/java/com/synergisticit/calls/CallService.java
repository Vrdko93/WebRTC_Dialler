package com.synergisticit.calls;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Sort;
import org.springframework.messaging.simp.SimpMessagingTemplate;

@Service
@RequiredArgsConstructor
public class CallService {

    private final CallRepository callRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public CallEntity createCall(String tenantId) {

        CallEntity call = new CallEntity();

        call.setTenantId(tenantId);
        call.setStatus(CallStatus.RINGING);
        call.setStartedAt(LocalDateTime.now());

        CallEntity savedCall = callRepository.save(call);

//        messagingTemplate.convertAndSend(
//                "/topic/calls/" + savedCall.getId(),
//                new CallEvent(savedCall.getId(), savedCall.getStatus())
//        );

        return savedCall;
    }

    public CallEntity answerCall(Long callId) {

        CallEntity call = callRepository.findById(callId)
        		.orElseThrow(() -> new RuntimeException("Call not found"));

        call.setStatus(CallStatus.ANSWERED);

        CallEntity savedCall = callRepository.save(call);

//        messagingTemplate.convertAndSend(
//                "/topic/calls/" + callId,
//                new CallEvent(callId, savedCall.getStatus())
//        );

        return savedCall;
    }

    public CallEntity hangupCall(Long callId) {

        CallEntity call = callRepository.findById(callId)
                .orElseThrow(() -> new RuntimeException("Call not found"));

        call.setStatus(CallStatus.HANGUP);
        call.setEndedAt(LocalDateTime.now());

        CallEntity savedCall = callRepository.save(call);

//        messagingTemplate.convertAndSend(
//                "/topic/calls/" + callId,
//                new CallEvent(callId, savedCall.getStatus())
//        );

        return savedCall;
    }

    public CallEntity getCall(Long callId) {

        return callRepository.findById(callId)
                .orElseThrow(() -> new RuntimeException("Call not found"));
    }
    
    public List<CallEntity> getAllCalls() {
    	
        return callRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }
}
