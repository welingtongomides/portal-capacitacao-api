package br.gov.rj.pcapacitacao.service.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DataExtensoUtil {

	public static String formatarDataPorExtenso(LocalDateTime data) {
        if (data == null) {
            return "Data inválida";
        }

        DateTimeFormatter formatador = DateTimeFormatter
            .ofPattern("dd 'de' MMMM 'de' yyyy")
            .withLocale(new Locale("pt", "BR"));

        return data.format(formatador);
    }
	
	public static String dataToString(LocalDateTime data) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return  data != null ? 	data.format(formatter) : "-";
	}
}
