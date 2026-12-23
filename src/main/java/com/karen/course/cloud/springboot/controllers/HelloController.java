package com.karen.course.cloud.springboot.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Hello", description = "API de saludo")
public class HelloController {

	@GetMapping(path = "/api/hello", produces = MediaType.TEXT_PLAIN_VALUE)
	@Operation(summary = "Devuelve un saludo en texto plano")
	public String hello() {
		return "Hola desde Spring Boot 4, ¡qué tal!";
	}

}
