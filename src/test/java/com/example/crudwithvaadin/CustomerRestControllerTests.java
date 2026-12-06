package com.example.crudwithvaadin;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests of the REST API. The application starts with five customers
 * (see CrudWithVaadinApplication). Every test is rolled back, so tests do not
 * change the data for each other.
 */
@SpringBootTest
@Transactional
public class CustomerRestControllerTests {

	private static final String JOHN = """
			{"firstName":"John","lastName":"Smith","email":"john.smith@example.com"}""";

	@Autowired
	private WebApplicationContext context;

	@Autowired
	private CustomerRepository repository;

	private MockMvc mockMvc;

	@BeforeEach
	public void setup() {
		this.mockMvc = MockMvcBuilders.webAppContextSetup(this.context).build();
	}

	@Test
	public void shouldReturnAllCustomers() throws Exception {
		mockMvc.perform(get("/api/customers"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$", hasSize(5)));
	}

	@Test
	public void shouldFilterCustomersByName() throws Exception {
		mockMvc.perform(get("/api/customers").param("name", "bau"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$", hasSize(2)));
	}

	@Test
	public void shouldReturnCustomerById() throws Exception {
		Customer saved = repository.save(new Customer("Josh", "Long", "josh.long@example.com"));

		mockMvc.perform(get("/api/customers/" + saved.getId()))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.firstName").value("Josh"))
			.andExpect(jsonPath("$.email").value("josh.long@example.com"));
	}

	@Test
	public void shouldReturn404WhenCustomerDoesNotExist() throws Exception {
		mockMvc.perform(get("/api/customers/999999"))
			.andExpect(status().isNotFound())
			.andExpect(jsonPath("$.status").value(404));
	}

	@Test
	public void shouldReturn400WhenIdIsNotANumber() throws Exception {
		mockMvc.perform(get("/api/customers/abc"))
			.andExpect(status().isBadRequest());
	}

	@Test
	public void shouldCreateCustomer() throws Exception {
		mockMvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(JOHN))
			.andExpect(status().isCreated())
			.andExpect(header().exists("Location"))
			.andExpect(jsonPath("$.id").isNumber())
			.andExpect(jsonPath("$.lastName").value("Smith"));
	}

	@Test
	public void shouldReturn400WhenFirstNameIsEmpty() throws Exception {
		String body = """
				{"firstName":"","lastName":"Smith","email":"john.smith@example.com"}""";

		mockMvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content(body))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.message").value("firstName must not be empty"));
	}

	@Test
	public void shouldUpdateCustomer() throws Exception {
		Customer saved = repository.save(new Customer("Josh", "Long", "josh.long@example.com"));

		mockMvc.perform(put("/api/customers/" + saved.getId()).contentType(MediaType.APPLICATION_JSON).content(JOHN))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.firstName").value("John"));
	}

	@Test
	public void shouldReturn404WhenUpdatingMissingCustomer() throws Exception {
		mockMvc.perform(put("/api/customers/999999").contentType(MediaType.APPLICATION_JSON).content(JOHN))
			.andExpect(status().isNotFound());
	}

	@Test
	public void shouldDeleteCustomer() throws Exception {
		Customer saved = repository.save(new Customer("Josh", "Long", "josh.long@example.com"));

		mockMvc.perform(delete("/api/customers/" + saved.getId()))
			.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/customers/" + saved.getId()))
			.andExpect(status().isNotFound());
	}

	@Test
	public void shouldReturnApplicationInfo() throws Exception {
		mockMvc.perform(get("/api/info"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.studentId").value("73196"));
	}

}
