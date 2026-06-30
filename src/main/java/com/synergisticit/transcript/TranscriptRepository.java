package com.synergisticit.transcript;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TranscriptRepository extends JpaRepository<TranscriptEntity, Long> {

	TranscriptEntity findByCallId(Long callId);
}
