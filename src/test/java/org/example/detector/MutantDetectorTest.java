package org.example.detector;

import org.example.exception.InvalidDnaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MutantDetectorTest {

    private final MutantDetector detector = new MutantDetector();

    @Test
    void testMutantHorizontal() {
        String[] dna = {
                "AAAA",
                "CCCC",
                "TGAT",
                "TTAT"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void testMutantVertical() {
        String[] dna = {
                "ATGC",
                "ATGC",
                "ATGC",
                "ATGC"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void testMutantDiagonalPrincipal() {
        String[] dna = {
                "AAAA",
                "CACC",
                "TCAC",
                "GGGA"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void testMutantDiagonalSecundaria() {
        String[] dna = {
                "AAAT",
                "CAAA",
                "ACAA",
                "TCAA"
        };
        assertTrue(detector.isMutant(dna));
    }

    @Test
    void testNonMutant() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };
        assertFalse(detector.isMutant(dna));
    }

    @Test
    void testHumanWithOneSequenceOnly() {
        String[] dna = {
                "AAAAGC",
                "CAGTGC",
                "TTATTT",
                "AGACGG",
                "GCGTCA",
                "TCACTG"
        };
        assertFalse(detector.isMutant(dna)); // solo una secuencia
    }

    @Test
    void testInvalidCharacters() {
        String[] dna = { "ABCD", "TTTT", "CCCC", "AAAA" };

        assertThrows(InvalidDnaException.class,
                () -> detector.isMutant(dna));
    }

    @Test
    void testMatrixNotNxN() {
        String[] dna = { "ATGC", "CAGT", "TTATG" };

        assertThrows(InvalidDnaException.class,
                () -> detector.isMutant(dna));
    }

    @Test
    void testEmptyArray() {
        String[] dna = {};

        assertThrows(InvalidDnaException.class,
                () -> detector.isMutant(dna));
    }
}
