package br.gov.rj.pcapacitacao.service.utils;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class DateUtils {

	public static Date toDate(ZonedDateTime zdt) {
		if (zdt != null) {
			return Date.from(zdt.toInstant());
		}
		return null;
	}

	public static Date toDate(LocalDate ldt) {
		if (ldt != null) {
			return Date.from(ldt.atStartOfDay(zonaBRPadrao()).toInstant());
		}
		return null;
	}

	public static ZoneId zonaBRPadrao() {
		return ZoneId.of("America/Sao_Paulo");
	}

	public static ZonedDateTime toStartOfDay(LocalDate ldt) {
		if (ldt != null) {
			return ldt.atStartOfDay(zonaBRPadrao());
		}
		return null;
	}

	public static ZonedDateTime toEndOfDay(LocalDate ldt) {

		if (ldt != null) {
			return ldt.atTime(LocalTime.MAX).atZone(zonaBRPadrao());
		}
		return null;

	}

	public static LocalDate toLocalDate(Date dt) {
		if (dt != null) {
			return Instant.ofEpochMilli(dt.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
		}
		return null;
	}

	public static String toString(Date dt, String formato) {
		if (dt == null) {
			return "";
		}
		// Formato desejado
		SimpleDateFormat formatter = new SimpleDateFormat(formato, new Locale("pt", "BR"));

		// Formata a data
		return formatter.format(dt);
	}

	public static String toString(ZonedDateTime dt, String formato) {
		if (dt == null) {
			return "";
		}
		return dt.format(DateTimeFormatter.ofPattern(formato, new Locale("pt", "BR")));
	}

	public static String toString(LocalDate dt, String formato) {
		if (dt == null) {
			return "";
		}
		return dt.format(DateTimeFormatter.ofPattern(formato, new Locale("pt", "BR")));
	}

	public static String toString(LocalDateTime dt, String formato) {
		if (dt == null) {
			return "";
		}
		return dt.format(DateTimeFormatter.ofPattern(formato, new Locale("pt", "BR")));
	}
}
