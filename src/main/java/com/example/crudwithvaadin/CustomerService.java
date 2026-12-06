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

	public List<Customer> findAll() {
		return repository.findAll();
	}

	public Customer findById(Long id) {
		return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
	}

	public Customer create(CustomerRequest request) {
		Customer customer = new Customer(request.firstName(), request.lastName(), request.email());
		return repository.save(customer);
	}

	public Customer update(Long id, CustomerRequest request) {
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

}
