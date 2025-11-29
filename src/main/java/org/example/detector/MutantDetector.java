package org.example.detector;

import org.example.exception.InvalidDnaException;
import org.springframework.stereotype.Component;

@Component
public class MutantDetector {

    private static final int SEQ = 4;

    public boolean isMutant(String[] dna) {
        validate(dna);

        int n = dna.length;
        char[][] m = new char[n][n];

        for (int i = 0; i < n; i++) {
            m[i] = dna[i].toCharArray();
        }

        int found = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                char x = m[r][c];

                if (c <= n - SEQ && check(m, r, c, 0, 1, x))
                    found++;
                if (r <= n - SEQ && check(m, r, c, 1, 0, x))
                    found++;
                if (r <= n - SEQ && c <= n - SEQ && check(m, r, c, 1, 1, x))
                    found++;
                if (r <= n - SEQ && c >= SEQ - 1 && check(m, r, c, 1, -1, x))
                    found++;

                if (found > 1)
                    return true;
            }
        }

        return false;
    }

    private boolean check(char[][] m, int r, int c, int dr, int dc, char x) {
        for (int k = 1; k < SEQ; k++) {
            if (m[r + dr * k][c + dc * k] != x) {
                return false;
            }
        }
        return true;
    }

    private void validate(String[] dna) {
        if (dna == null || dna.length == 0)
            throw new InvalidDnaException("DNA vacío");

        int n = dna.length;

        for (String row : dna) {
            if (row.length() != n)
                throw new InvalidDnaException("Matriz no NxN");

            if (!row.matches("[ATCG]+"))
                throw new InvalidDnaException("ADN inválido");
        }
    }
}
