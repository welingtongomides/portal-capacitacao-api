package br.gov.rj.pcapacitacao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import br.gov.rj.pcapacitacao.config.messages.MessageKeyEnum;
import br.gov.rj.pcapacitacao.config.messages.MessageSource;
import br.gov.rj.pcapacitacao.exception.dto.ExceptionEventDto;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class RecursoNaoEncontradoException extends ApplicationException {
	private static final long serialVersionUID = 1500932297309985950L;

	public RecursoNaoEncontradoException() {
		super("O recurso solicitado não foi encontrado");
	}

	public RecursoNaoEncontradoException(MessageKeyEnum messageKey) {
		this();
		addMessage(messageKey);
	}

	public RecursoNaoEncontradoException(MessageKeyEnum messageKey, Object... values) {
		this();
		addMessage(messageKey, values);
	}

	public RecursoNaoEncontradoException addMessage(MessageKeyEnum messageKey) {
		getMessageEvents()
				.add(new ExceptionEventDto(messageKey.getKey(), MessageSource.get().message(messageKey.getKey())));
		return this;
	}

	public RecursoNaoEncontradoException addMessage(MessageKeyEnum messageKey, Object... values) {
		getMessageEvents().add(
				new ExceptionEventDto(messageKey.getKey(), MessageSource.get().message(messageKey.getKey(), values)));
		return this;
	}

}
