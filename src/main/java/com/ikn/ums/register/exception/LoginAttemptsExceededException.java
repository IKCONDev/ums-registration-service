package com.ikn.ums.register.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginAttemptsExceededException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String errorCode;
	private String errorMessage;
	
    public LoginAttemptsExceededException(String errorCode, String errorMessage) {
        super(String.format("ErrorCode: %s, ErrorMessage: %s", errorCode, errorMessage));
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
	
	public LoginAttemptsExceededException() {
		super("An unspecified login attempts exceeded exception occurred.");
	}


}
