package com.synergisticit.calls;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CallEvent {

    private Long callId;
    private CallStatus status;
}
