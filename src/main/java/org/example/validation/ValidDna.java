package org.example.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = DnaValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidDna {

    String message() default "ADN inválido: debe ser una matriz NxN con caracteres A, T, C, G";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
