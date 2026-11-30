package com.iberdrola.demo.exception;

import org.springframework.http.HttpStatus;

public class ApiException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = -8361245880184891842L;
	private final HttpStatus status;

	
    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
    
}
