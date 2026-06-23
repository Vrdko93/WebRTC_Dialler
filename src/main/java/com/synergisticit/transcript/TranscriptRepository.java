package com.synergisticit.transcript;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TranscriptRepository extends JpaRepository<TranscriptEntity, Long> {

	List<TranscriptEntity> findByCallIdOrderByTimestampAsc(Long callId);
}
