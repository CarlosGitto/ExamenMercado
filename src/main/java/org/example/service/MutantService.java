package org.example.service;

import org.example.detector.MutantDetector;
import org.example.entity.DnaRecord;
import org.example.repository.DnaRecordRepository;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class MutantService {

    private final MutantDetector detector;
    private final DnaRecordRepository repo;

    public MutantService(MutantDetector detector, DnaRecordRepository repo) {
        this.detector = detector;
        this.repo = repo;
    }

    public boolean process(String[] dna) {
        String hash = hash(dna);

        return repo.findByDnaHash(hash)
                .map(DnaRecord::isMutant)
                .orElseGet(() -> {
                    boolean isMutant = detector.isMutant(dna);
                    repo.save(new DnaRecord(hash, isMutant));
                    return isMutant;
                });
    }

    String hash(String[] dna) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String joined = String.join("-", dna);
            return HexFormat.of().formatHex(md.digest(joined.getBytes()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
