package com.ikn.ums.register.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmptyOTPException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	private String errorCode;
	private String errorMessage;
	
    public EmptyOTPException(String errorCode, String errorMessage) {
        super(String.format("ErrorCode: %s, ErrorMessage: %s", errorCode, errorMessage));
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
	
	public EmptyOTPException() {
		super("An unspecified empty otp exception occurred.");
	}



}
