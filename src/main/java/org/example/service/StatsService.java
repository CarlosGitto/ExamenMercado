package org.example.service;

import org.example.dto.StatsResponse;
import org.example.repository.DnaRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    private final DnaRecordRepository repo;

    public StatsService(DnaRecordRepository repo) {
        this.repo = repo;
    }

    public StatsResponse getStats() {
        long mutants = repo.countByMutantTrue();
        long humans = repo.countByMutantFalse();

        double ratio = humans == 0 ? 0.0 : (double) mutants / humans;

        return StatsResponse.builder()
                .countMutantDna(mutants)
                .countHumanDna(humans)
                .ratio(ratio)
                .build();
    }
}
