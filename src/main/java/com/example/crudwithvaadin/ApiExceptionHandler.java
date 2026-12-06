package com.example.crudwithvaadin;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Turns exceptions from CustomerRestController into JSON error responses.
 * It is limited to that controller, so the Vaadin GUI is not affected.
 */
@RestControllerAdvice(assignableTypes = CustomerRestController.class)
public class ApiExceptionHandler {

	// 404: no customer with this id
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFound(CustomerNotFoundException e) {
		return error(HttpStatus.NOT_FOUND, e.getMessage());
	}

	// 400: empty name or wrong email in the request body
	@ExceptionHandler(InvalidCustomerException.class)
	public ResponseEntity<ErrorResponse> handleInvalid(InvalidCustomerException e) {
		return error(HttpStatus.BAD_REQUEST, e.getMessage());
	}

	// 400: the id in the URL is not a number, for example /api/customers/abc
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ErrorResponse> handleWrongId(MethodArgumentTypeMismatchException e) {
		return error(HttpStatus.BAD_REQUEST, "Customer id must be a number");
	}

	// 400: the request body is missing or is not valid JSON
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponse> handleBadJson(HttpMessageNotReadableException e) {
		return error(HttpStatus.BAD_REQUEST, "Request body is missing or is not valid JSON");
	}

	private ResponseEntity<ErrorResponse> error(HttpStatus status, String message) {
		ErrorResponse body = new ErrorResponse(status.value(), status.getReasonPhrase(), message);
		return ResponseEntity.status(status).body(body);
	}

}
