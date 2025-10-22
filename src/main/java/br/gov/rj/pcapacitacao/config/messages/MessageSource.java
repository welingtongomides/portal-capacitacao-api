package br.gov.rj.pcapacitacao.config.messages;

import java.util.Locale;

import org.springframework.context.support.ResourceBundleMessageSource;

public class MessageSource {
	private static final ResourceBundleMessageSource messageSource;
	static {
		messageSource = new ResourceBundleMessageSource();
		messageSource.setBasenames("properties/messages");
		messageSource.setDefaultEncoding("UTF-8");
	}
	private static MessageSource INSTANCIA;

	public static MessageSource get() {
		if (INSTANCIA == null) {
			INSTANCIA = new MessageSource();
		}
		return INSTANCIA;
	}

	public static ResourceBundleMessageSource getMessageSource() {
		return messageSource;
	}

	private MessageSource() {
	}

	public String message(String key) {
		return messageSource.getMessage(key, null, Locale.getDefault());
	}

	public String message(String key, Object... values) {
		return messageSource.getMessage(key, values, Locale.getDefault());
	}

}
