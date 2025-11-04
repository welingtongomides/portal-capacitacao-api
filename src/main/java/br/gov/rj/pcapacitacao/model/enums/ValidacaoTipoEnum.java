package br.gov.rj.pcapacitacao.model.enums;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TipoEnumValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidacaoTipoEnum {

    String message() default "Código inválido para o tipo informado.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * Enum que será validado.
     */
    Class<? extends Enum<?>> value();
}