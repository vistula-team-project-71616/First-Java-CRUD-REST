package com.example.crudwithvaadin;

/**
 * Thrown by CustomerService when the request body has missing or wrong data.
 */
public class InvalidCustomerException extends RuntimeException {

	public InvalidCustomerException(String message) {
		super(message);
	}

}
