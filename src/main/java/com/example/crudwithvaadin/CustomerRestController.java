package com.example.crudwithvaadin;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API for customers. Every method only reads the request, calls
 * CustomerService and chooses the HTTP status code.
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

	private final CustomerService service;

	public CustomerRestController(CustomerService service) {
		this.service = service;
	}

	// 200 OK. GET /api/customers?name=John returns only matching customers
	@GetMapping
	public List<Customer> getAll(@RequestParam(required = false) String name) {
		return service.findAll(name);
	}

	// 200 OK, or 404 if there is no such customer
	@GetMapping("/{id}")
	public Customer getById(@PathVariable Long id) {
		return service.findById(id);
	}

	// 201 Created with a Location header that points to the new customer
	@PostMapping
	public ResponseEntity<Customer> create(@RequestBody CustomerRequest request) {
		Customer created = service.create(request);
		URI location = URI.create("/api/customers/" + created.getId());
		return ResponseEntity.created(location).body(created);
	}

	// 200 OK, or 404 if there is no such customer
	@PutMapping("/{id}")
	public Customer update(@PathVariable Long id, @RequestBody CustomerRequest request) {
		return service.update(id, request);
	}

	// 204 No Content, or 404 if there is no such customer
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}

}
