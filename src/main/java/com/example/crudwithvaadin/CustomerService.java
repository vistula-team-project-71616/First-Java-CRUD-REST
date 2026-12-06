package com.example.crudwithvaadin;

import java.util.List;

import org.springframework.stereotype.Service;

/**
 * Business logic of the REST API. The controller calls this class and this
 * class calls the repository, the same repository the Vaadin GUI uses.
 */
@Service
public class CustomerService {

	private final CustomerRepository repository;

	public CustomerService(CustomerRepository repository) {
		this.repository = repository;
	}

	// name is the optional ?name= filter: no name means all customers
	public List<Customer> findAll(String name) {
		if (name == null || name.isBlank()) {
			return repository.findAll();
		}
		return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
	}

	public Customer findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
	}

	public Customer create(CustomerRequest request) {
		validate(request);
		Customer customer = new Customer(request.firstName(), request.lastName(), request.email());
		return repository.save(customer);
	}

	public Customer update(Long id, CustomerRequest request) {
		validate(request);
		Customer customer = findById(id);
		customer.setFirstName(request.firstName());
		customer.setLastName(request.lastName());
		customer.setEmail(request.email());
		return repository.save(customer);
	}

	public void delete(Long id) {
		Customer customer = findById(id);
		repository.delete(customer);
	}

	// Checks the request body. A failed check ends as 400 Bad Request.
	private void validate(CustomerRequest request) {
		if (request.firstName() == null || request.firstName().isBlank()) {
			throw new InvalidCustomerException("firstName must not be empty");
		}
		if (request.lastName() == null || request.lastName().isBlank()) {
			throw new InvalidCustomerException("lastName must not be empty");
		}
		if (request.email() == null || !request.email().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			throw new InvalidCustomerException("email must be a valid email address");
		}
	}

}
