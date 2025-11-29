package org.example.service;

import org.example.dto.StatsResponse;
import org.example.repository.DnaRecordRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StatsServiceTest {

    private final DnaRecordRepository repo = mock(DnaRecordRepository.class);
    private final StatsService service = new StatsService(repo);

    @Test
    void testStatsWithHumans() {
        when(repo.countByMutantTrue()).thenReturn(40L);
        when(repo.countByMutantFalse()).thenReturn(100L);

        StatsResponse stats = service.getStats();

        assertEquals(40L, stats.getCountMutantDna());
        assertEquals(100L, stats.getCountHumanDna());
        assertEquals(0.4, stats.getRatio(), 0.0001);
    }

    @Test
    void testStatsWithZeroHumans() {
        when(repo.countByMutantTrue()).thenReturn(10L);
        when(repo.countByMutantFalse()).thenReturn(0L);

        StatsResponse stats = service.getStats();

        assertEquals(10L, stats.getCountMutantDna());
        assertEquals(0L, stats.getCountHumanDna());
        assertEquals(0.0, stats.getRatio());
    }
}
