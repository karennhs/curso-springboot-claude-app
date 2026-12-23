package com.karen.course.cloud.springboot.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@Tag(name = "Hello", description = "API de saludo")
public class HelloController {

	@GetMapping(path = "/api/hello", produces = MediaType.APPLICATION_JSON_VALUE)
	@Operation(summary = "Devuelve un saludo en formato JSON")
	public Map<String, Object> hello() {
		Map<String, Object> response = new LinkedHashMap<>();
		response.put("message", "Hola desde Spring Boot 4, ¡qué tal! ¿cómo estás? desde un map Yo bien");
		response.put("date", LocalDate.now());
		return response;
	}

}
