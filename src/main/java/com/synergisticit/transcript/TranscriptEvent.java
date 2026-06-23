package com.synergisticit.transcript;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TranscriptEvent {

    private Long callId;
    private String speaker;
    private String text;
}
