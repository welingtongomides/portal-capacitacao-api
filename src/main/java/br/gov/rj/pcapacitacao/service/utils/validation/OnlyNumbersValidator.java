package br.gov.rj.pcapacitacao.service.utils.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class OnlyNumbersValidator implements ConstraintValidator<OnlyNumbers, String> {
	private OnlyNumbers onlyNumbers;

	@Override
	public void initialize(OnlyNumbers constraintAnnotation) {
		this.onlyNumbers = constraintAnnotation;
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if (value == null ) {
			return true;
		}

		if(onlyNumbers.max() != 0 && value.length() > onlyNumbers.max()){
			return false;
		}

		if(onlyNumbers.min() != 0 && value.length() < onlyNumbers.min()){
			return false;
		}

		String regex = onlyNumbers.decimal() ? "-?[0-9][0-9\\.\\,]*" : "-?[0-9]+";
		return value.matches(regex);
	}

}
