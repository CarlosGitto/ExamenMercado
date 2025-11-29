package org.example.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class DnaValidator implements ConstraintValidator<ValidDna, List<String>> {

    @Override
    public boolean isValid(List<String> dna, ConstraintValidatorContext context) {

        if (dna == null || dna.isEmpty()) {
            buildMessage(context, "El ADN no puede estar vacío");
            return false;
        }

        int n = dna.size();

        for (String row : dna) {
            if (row == null || row.length() != n) {
                buildMessage(context, "El ADN debe ser una matriz NxN (todas las filas del mismo largo)");
                return false;
            }
            if (!row.matches("[ACGT]+")) {
                buildMessage(context, "El ADN solo puede contener las letras A, C, G, T");
                return false;
            }
        }

        return true;
    }

    private void buildMessage(ConstraintValidatorContext context, String message) {
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(message).addConstraintViolation();
    }
}
