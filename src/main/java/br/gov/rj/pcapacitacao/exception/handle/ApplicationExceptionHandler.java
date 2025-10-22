package br.gov.rj.pcapacitacao.exception.handle;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.dto.ExceptionDto;

@ControllerAdvice
public class ApplicationExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler({ ApplicationException.class })
	public ResponseEntity<Object> gerenciarApplicationException(ApplicationException ex, WebRequest request) {

		HttpStatus code = getResponseCode(ex);
		ExceptionDto dto = new ExceptionDto(code.value(),
				ex.getClass().getSimpleName(), ex.getMessage(), ex.getMessageEvents());

		return new ResponseEntity<>(dto, null, code);
	}

	private HttpStatus getResponseCode(ApplicationException ex) {
		if (ex == null) {
			return HttpStatus.INTERNAL_SERVER_ERROR;
		}
		return ex.getClass().getAnnotation(ResponseStatus.class).value();
	}

}