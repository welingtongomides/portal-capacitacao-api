package br.gov.rj.pcapacitacao.exception.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "httpStatus", "message", "exception", "exceptionEvents" })
public class ExceptionDto {

	@JsonProperty("httpStatus")
	private int httpStatus;

	@JsonProperty("exception")
	private String exception;

	@JsonProperty("message")
	private String message;

	@JsonProperty("exceptionEvents")
	private List<? extends ExceptionEventDto> exceptionEvents;

	public ExceptionDto(int httpStatus, String exception, String message,
			List<? extends ExceptionEventDto> exceptionEvents) {
		this.httpStatus = httpStatus;
		this.message = message;
		this.exception = exception;
		this.exceptionEvents = exceptionEvents;
	}

	public List<? extends ExceptionEventDto> getExceptionEvents() {
		return exceptionEvents;
	}

	public int getHttpStatus() {
		return httpStatus;
	}

	public void setHttpStatus(int httpStatus) {
		this.httpStatus = httpStatus;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public void setExceptionEvents(List<? extends ExceptionEventDto> exceptionEvents) {
		this.exceptionEvents = exceptionEvents;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

}
