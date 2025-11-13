package br.gov.rj.pcapacitacao.service.utils.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;


@Constraint(validatedBy = OnlyNumbersValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface OnlyNumbers {

	String message() default "Campo inválido. Apenas numero são permitidos.";

	int max() default 0;

	int min() default 0;

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

	boolean decimal() default false;

}
