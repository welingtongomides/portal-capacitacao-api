package br.gov.rj.pcapacitacao.service.utils.validation;

import java.util.ArrayList;
import java.util.Arrays;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UFValidator implements ConstraintValidator<UF, Object> {

	private final ArrayList<String> LISTA_UF = new ArrayList<String>(
			Arrays.asList("AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG", "PA", "PB",
					"PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"));

	@Override
	public boolean isValid(Object value, ConstraintValidatorContext context) {
		if (value == null) {
			return true;
		}

		String data = String.valueOf(value);

		if (data.length() == 2 && LISTA_UF.contains(data.toUpperCase())) {
			return true;
		} else {
			return false;
		}

	}

}
