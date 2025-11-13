package br.gov.rj.pcapacitacao.service.utils.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CPFValidator implements ConstraintValidator<CPF, Object> {
	private CPF cpf;
	private final int[] pesoCPF = { 11, 10, 9, 8, 7, 6, 5, 4, 3, 2 };

	@Override
	public void initialize(CPF constraintAnnotation) {
		this.cpf = constraintAnnotation;
	}

	@Override
	public boolean isValid(Object value, ConstraintValidatorContext context) {
		if (value == null) {
			return true;
		}

		String regex = cpf.decimal() ? "-?[0-9][0-9\\.\\,]*" : "-?[0-9]+";
		String data = String.valueOf(value);

		if (!data.matches(regex)) {
			return false;
		}

		if (data.length() == 11) {
			return validaCpf(data);
		} else {
			return false;
		}
	}

	private boolean validaCpf(String cpf) {
		if ((cpf == null) || (cpf.trim().length() != 11))
			return false;

		Integer digito1 = calcularDigito(cpf.substring(0, 9), pesoCPF);
		Integer digito2 = calcularDigito(cpf.substring(0, 9) + digito1, pesoCPF);
		return cpf.equals(cpf.substring(0, 9) + digito1.toString() + digito2.toString());
	}

	private int calcularDigito(String str, int[] peso) {
		int soma = 0;
		for (int indice = str.length() - 1, digito; indice >= 0; indice--) {
			digito = Integer.parseInt(str.substring(indice, indice + 1));
			soma += digito * peso[peso.length - str.length() + indice];
		}
		soma = 11 - soma % 11;
		return soma > 9 ? 0 : soma;
	}

}
