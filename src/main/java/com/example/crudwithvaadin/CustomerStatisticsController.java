package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Statistics endpoint: GET /api/customers/statistics.
 * The total is read from the database on every request.
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerStatisticsController {

	private static final String CONTRIBUTOR_STUDENT_ID = "71616";

	private final CustomerRepository repository;

	public CustomerStatisticsController(CustomerRepository repository) {
		this.repository = repository;
	}

	@GetMapping("/statistics")
	public CustomerStatistics statistics() {
		return new CustomerStatistics(repository.count(), CONTRIBUTOR_STUDENT_ID);
	}

	public record CustomerStatistics(long totalCustomers, String contributorStudentId) {
	}

}
