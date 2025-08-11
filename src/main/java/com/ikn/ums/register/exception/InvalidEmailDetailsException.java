package com.ikn.ums.register.exception;


	import lombok.Getter;
	import lombok.Setter;

	@Getter
	@Setter
	public class InvalidEmailDetailsException extends RuntimeException {

		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;
		private String errorCode;
		private String errorMessage;
		
	    /**
	     * Constructs an InvalidEmailDetailsException with a custom error code and message.
	     *
	     * @param errorCode the error code associated with the exception.
	     * @param errorMessage the detailed error message.
	     */
	    public InvalidEmailDetailsException(String errorCode, String errorMessage) {
	        super(String.format("ErrorCode: %s, ErrorMessage: %s", errorCode, errorMessage));
	        this.errorCode = errorCode;
	        this.errorMessage = errorMessage;
	    }
	    
	    /**
	     * Default constructor with a generic message.
	     */
		public InvalidEmailDetailsException() {
			 super("The Email Details provided is null or empty.");
		}
	}

