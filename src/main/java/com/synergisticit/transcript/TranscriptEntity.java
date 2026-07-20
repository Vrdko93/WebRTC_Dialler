package com.synergisticit.transcript;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "transcripts")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class TranscriptEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long callId;

    private String speaker;

    @Column(length = 5000)
    private String text;

    private LocalDateTime timestamp;
    
    @Column(name = "greeting")
    private Boolean greeting;

    @Column(name = "intent")
    private String intent;

    @Column(name = "confidence")
    private Double confidence;
    
    @Column(name = "summary")
    private String summary;
    
    private String nextBestAction;
}
