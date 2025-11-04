package br.gov.rj.pcapacitacao.model.enums;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Optional;

public class TipoEnumValidator implements ConstraintValidator<ValidacaoTipoEnum, Integer> {

    private Class<? extends Enum<?>> enumClass;

    @Override
    public void initialize(ValidacaoTipoEnum constraintAnnotation) {
        this.enumClass = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(Integer codigo, ConstraintValidatorContext context) {
        if (codigo == null) {
            return true;
        }

        try {
            // Procura um metodo getCodigo() no enum
            Method getCodigoMethod = enumClass.getMethod("getCodigo");

            // Verifica se existe algum valor com o código informado
            boolean exists = Arrays.stream(enumClass.getEnumConstants())
                    .map(e -> {
                        try {
                            return (Integer) getCodigoMethod.invoke(e);
                        } catch (Exception ex) {
                            return null;
                        }
                    })
                    .filter(c -> c != null)
                    .anyMatch(c -> c.equals(codigo));

            return exists;

        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException(
                    "O enum " + enumClass.getSimpleName() + " deve possuir um método getCodigo() retornando Integer");
        } catch (Exception e) {
            return false;
        }
    }
}