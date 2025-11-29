package org.example.service;

import org.example.detector.MutantDetector;
import org.example.entity.DnaRecord;
import org.example.repository.DnaRecordRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MutantServiceTest {

    private final MutantDetector detector = mock(MutantDetector.class);
    private final DnaRecordRepository repo = mock(DnaRecordRepository.class);
    private final MutantService service = new MutantService(detector, repo);

    @Test
    void testUsesSavedRecordWhenHashExists() {
        String[] dna = { "AAAA", "CCCC", "TTTT", "GGGG" };

        String hash = service.hash(dna);

        when(repo.findByDnaHash(hash))
                .thenReturn(Optional.of(new DnaRecord(hash, true)));

        boolean result = service.process(dna);

        assertTrue(result);
        verify(detector, never()).isMutant(any());
        verify(repo, never()).save(any());
    }

    @Test
    void testSavesNewRecordWhenNotExists() {
        String[] dna = { "AAAA", "CCCC", "TTTT", "GGGG" };
        String hash = service.hash(dna);

        when(repo.findByDnaHash(hash)).thenReturn(Optional.empty());
        when(detector.isMutant(dna)).thenReturn(true);

        boolean result = service.process(dna);

        assertTrue(result);
        ArgumentCaptor<DnaRecord> captor = ArgumentCaptor.forClass(DnaRecord.class);
        verify(repo).save(captor.capture());

        DnaRecord saved = captor.getValue();
        assertEquals(hash, saved.getDnaHash());
        assertTrue(saved.isMutant());
    }
}
