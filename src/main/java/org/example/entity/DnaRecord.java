package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "dna_records", uniqueConstraints = {
        @UniqueConstraint(name = "uk_dna_hash", columnNames = "dna_hash")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DnaRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dna_hash", nullable = false, updatable = false)
    private String dnaHash;

    @Column(name = "is_mutant", nullable = false)
    private boolean mutant;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public DnaRecord(String dnaHash, boolean mutant) {
        this.dnaHash = dnaHash;
        this.mutant = mutant;
    }
}
