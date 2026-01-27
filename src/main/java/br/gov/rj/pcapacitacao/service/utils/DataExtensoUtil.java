package br.gov.rj.pcapacitacao.service.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DataExtensoUtil {

	public static String formatarDataPorExtenso(LocalDateTime data) {
        if (data == null) {
            return "Data inválida";
        }

        // Definimos o padrão de formatação e o Locale para garantir que o mês venha em português
        DateTimeFormatter formatador = DateTimeFormatter
            .ofPattern("dd 'de' MMMM 'de' yyyy")
            .withLocale(new Locale("pt", "BR"));

        return data.format(formatador);
    }
}
