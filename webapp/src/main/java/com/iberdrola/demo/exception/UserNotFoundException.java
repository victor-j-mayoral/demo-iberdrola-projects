package com.iberdrola.demo.exception;


public class UserNotFoundException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 8517844408430990759L;

	
	public UserNotFoundException(Long id) {
        super("No se encontró el Usuario con id " + id);
    }
	
}
