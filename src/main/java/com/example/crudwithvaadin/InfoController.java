package com.example.crudwithvaadin;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Application information endpoint: GET /api/info.
 * The values are read from application.properties.
 */
@RestController
public class InfoController {

	@Value("${app.student-id}")
	private String studentId;

	@Value("${spring.application.name}")
	private String applicationName;

	@Value("${app.version}")
	private String version;

	@GetMapping("/api/info")
	public Info info() {
		return new Info(studentId, applicationName, version);
	}

	public record Info(String studentId, String applicationName, String version) {
	}

}
