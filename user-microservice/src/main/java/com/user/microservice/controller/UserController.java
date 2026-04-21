package com.user.microservice.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.microservice.dto.UserRequest;
import com.user.microservice.dto.UserResponse;
import com.user.microservice.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;

	// Constructor injection
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}

	@GetMapping
	ResponseEntity<List<UserResponse>> getAllUsers() {
		List<UserResponse> users = userService.fetchAllUsers();
		return new ResponseEntity<List<UserResponse>>(users, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	ResponseEntity<UserResponse> getUser(@PathVariable String id) {
		UserResponse user = userService.getUser(id);
		return new ResponseEntity<UserResponse>(user, HttpStatus.OK);
	}

	@PostMapping
	ResponseEntity<String> createUser(@RequestBody UserRequest userRequest) {
		UserResponse newUser = userService.createUser(userRequest);
		return ResponseEntity.ok("User created successfully " + newUser.getId());
	}

	@PutMapping("/{id}")
	ResponseEntity<String> updateUser(@RequestBody UserRequest userRequest, @PathVariable String id) {
		boolean result = userService.updateUser(userRequest, id);
		if (result) {
			return ResponseEntity.ok("User updated successfully " + id);
		} else {
			return ResponseEntity.ok("User NOT updated " + id);

		}
	}

	@DeleteMapping("/{id}")
	ResponseEntity<String> deleteUser(@PathVariable String id) {
		userService.deleteUser(id);
		return new ResponseEntity<String>("User DELETED " + id, HttpStatus.OK);

	}

}
