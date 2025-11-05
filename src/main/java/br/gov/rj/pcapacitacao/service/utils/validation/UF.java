package br.gov.rj.pcapacitacao.service.utils.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = UFValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface UF {

	String message() default "Sigla da UF inválida.";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
