package com.banking.exception;

public class InvalidAccountException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2L;
	
	InvalidAccountException(String message){
		super(message);
	}

}
