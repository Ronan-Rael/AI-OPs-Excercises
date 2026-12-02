package com.banking.exception;

public class InvalidCustomerException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3L;
	
	public InvalidCustomerException(String message){
		super(message);
	}
}
