package com.ikn.ums.register.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BadRequestException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String errorCode;
	private String errorMessage;

	public BadRequestException(String errorCode, String errorMessage) {
		// super();
		super(errorMessage, new Throwable(errorCode));
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	public BadRequestException() {
		super("An unspecified badRequest exception occurred.");
	}

}
