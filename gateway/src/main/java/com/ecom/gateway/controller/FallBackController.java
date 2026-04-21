package com.ecom.gateway.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallBackController {

	@GetMapping("/fallback/users")
	public ResponseEntity<List<String>> userFallBack() {
		return new ResponseEntity<List<String>>(Collections.singletonList("User Microservice is DOWN"),
				HttpStatus.SERVICE_UNAVAILABLE);
	}
}
