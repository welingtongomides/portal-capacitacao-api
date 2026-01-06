package br.gov.rj.pcapacitacao.exception;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import br.gov.rj.pcapacitacao.exception.dto.ExceptionEventDto;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class ApplicationExceptionRuntime extends RuntimeException {
	private static final long serialVersionUID = -5477456419645163704L;

	private List<ExceptionEventDto> exceptionEvents = new ArrayList<>();

	public ApplicationExceptionRuntime(String message) {
		super(message);
	}

	public ApplicationExceptionRuntime(String message, ExceptionEventDto... events) {
		super(message);
		this.exceptionEvents.addAll(Arrays.asList(events));
	}

	public ApplicationExceptionRuntime(String message, Throwable cause, ExceptionEventDto... events) {
		super(message, cause);
		this.exceptionEvents.addAll(Arrays.asList(events));
	}

	public boolean existEvents() {
		if (this.exceptionEvents != null && this.exceptionEvents.size() > 0) {
			return true;
		}
		return false;
	}

	public List<ExceptionEventDto> getMessageEvents() {
		return this.exceptionEvents;
	}

	public void addEvent(ExceptionEventDto event) {
		getMessageEvents().add(event);
	}

}
