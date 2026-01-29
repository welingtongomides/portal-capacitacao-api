package br.gov.rj.pcapacitacao.service.utils;

public class NumeroExtensoUtil {
	
	private static final String[] UNIDADES = { "zero", "um", "dois", "três", "quatro", "cinco", "seis", "sete", "oito",
			"nove", "dez", "onze", "doze", "treze", "quatorze", "quinze", "dezesseis", "dezessete", "dezoito",
			"dezenove" };

	private static final String[] DEZENAS = { "", "", "vinte", "trinta", "quarenta", "cinquenta", "sessenta", "setenta",
			"oitenta", "noventa" };

	private static final String[] CENTENAS = { "", "cento", "duzentos", "trezentos", "quatrocentos", "quinhentos",
			"seiscentos", "setecentos", "oitocentos", "novecentos" };

	public static String formatarNumeroPorExtenso(Integer numero) {
		if (numero == null)
			return "";
		if (numero < 0 || numero > 10000)
			return String.valueOf(numero);
		if (numero == 0)
			return "0 (zero)";
		if (numero == 10000)
			return "10000 (dez mil)";

		return String.format("%d (%s)", numero, converter(numero));
	}

	private static String converter(int n) {
		if (n < 20)
			return UNIDADES[n];

		if (n < 100) {
			int dezena = n / 10;
			int resto = n % 10;
			return DEZENAS[dezena] + (resto > 0 ? " e " + converter(resto) : "");
		}

		if (n < 1000) {
			if (n == 100)
				return "cem";
			int centena = n / 100;
			int resto = n % 100;
			return CENTENAS[centena] + (resto > 0 ? " e " + converter(resto) : "");
		}

		// Caso de Milhares (1000 a 9999)
		int milhar = n / 1000;
		int resto = n % 1000;
		String prefixo = (milhar == 1) ? "mil" : converter(milhar) + " mil";

		if (resto == 0)
			return prefixo;

		// Regra do "e": se o resto for < 100 ou múltiplo de 100, usa-se "e"
		// Ex: 1005 (mil e cinco), 1100 (mil e cem). Caso contrário: 1150 (mil cento e
		// cinquenta)
		String separador = (resto < 100 || resto % 100 == 0) ? " e " : " ";

		return prefixo + separador + converter(resto);
	}
}