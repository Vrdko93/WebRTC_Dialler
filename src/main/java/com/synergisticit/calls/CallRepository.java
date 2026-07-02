package com.synergisticit.calls;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CallRepository extends JpaRepository<CallEntity, Long> {

	@Query("""
		    SELECT DATE(c.startedAt), COUNT(c)
		    FROM CallEntity c
		    GROUP BY DATE(c.startedAt)
		    ORDER BY DATE(c.startedAt)
		    """)
		List<Object[]> getCallsPerDay();
}
