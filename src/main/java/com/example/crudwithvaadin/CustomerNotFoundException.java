package com.example.crudwithvaadin;

/**
 * Thrown by CustomerService when there is no customer with the given id.
 */
public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException(Long id) {
		super("Customer with id " + id + " not found");
	}

}
