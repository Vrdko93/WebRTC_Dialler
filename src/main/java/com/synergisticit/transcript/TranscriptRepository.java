package com.synergisticit.transcript;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TranscriptRepository extends JpaRepository<TranscriptEntity, Long> {

	TranscriptEntity findByCallId(Long callId);
	
	@Query("""
		    SELECT t.intent, COUNT(t)
		    FROM TranscriptEntity t
		    GROUP BY t.intent
		    """)
		List<Object[]> getIntentBreakdown();
		
	@Query("""
			SELECT t.intent,
			       AVG(TIMESTAMPDIFF(SECOND, c.startedAt, c.endedAt))
			FROM TranscriptEntity t
			JOIN CallEntity c
			  ON t.callId = c.id
			WHERE c.endedAt IS NOT NULL
			  AND t.intent IS NOT NULL
			GROUP BY t.intent
			""")
			List<Object[]> getAverageDurationByIntent();
}
