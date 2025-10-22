package br.gov.rj.pcapacitacao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.config.messages.MessageSource;
import br.gov.rj.pcapacitacao.exception.dto.ExceptionEventDto;

@ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
public class NegocioException extends ApplicationException {
	private static final long serialVersionUID = 9144818862342015584L;

	public NegocioException() {
		super( "A solicitação não atende aos requisitos negociais definidos");
	}

	public NegocioException(MessageKeyEnum messageKey) {
		this();
		addEvent(messageKey);
	}

	public NegocioException(MessageKeyEnum messageKey, Object... values) {
		this();
		addEvent(messageKey, values);
	}

	public NegocioException addEvent(MessageKeyEnum messageKey) {
		getMessageEvents()
				.add(new ExceptionEventDto(messageKey.getKey(), MessageSource.get().message(messageKey.getKey())));
		return this;
	}

	public NegocioException addEvent(MessageKeyEnum messageKey, Object... values) {
		getMessageEvents().add(
				new ExceptionEventDto(messageKey.getKey(), MessageSource.get().message(messageKey.getKey(), values)));
		return this;
	}

}
