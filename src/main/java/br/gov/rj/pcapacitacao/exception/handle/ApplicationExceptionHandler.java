package br.gov.rj.pcapacitacao.exception.handle;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.gov.rj.pcapacitacao.exception.ApplicationException;
import br.gov.rj.pcapacitacao.exception.dto.ExceptionDto;
import br.gov.rj.pcapacitacao.exception.dto.ExceptionEventDto;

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


    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

    	List<ExceptionEventDto> exceptionEventDtoList = new ArrayList<ExceptionEventDto>();
		FieldError fieldErrorSpring;
    	
		for (ObjectError fieldError : ex.getBindingResult().getAllErrors()) {
			fieldErrorSpring = (FieldError) fieldError;
			ExceptionEventDto exceptionEventDto = new ExceptionEventDto("Campo '" + fieldErrorSpring.getField() + "': "
					+ fieldErrorSpring.getDefaultMessage() + " Valor informado: '"
					+ fieldErrorSpring.getRejectedValue() + "'");
			
			exceptionEventDtoList.add(exceptionEventDto);
		}
		
		ExceptionDto dto = new ExceptionDto(400,
				ex.getClass().getSimpleName(), "Erros de validação", exceptionEventDtoList);
		
		return new ResponseEntity<>(dto, null, HttpStatus.BAD_REQUEST);
	}
    
    
}