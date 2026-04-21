package com.user.microservice.service;

import java.util.List;

import com.user.microservice.dto.UserRequest;
import com.user.microservice.dto.UserResponse;

public interface UserService {

	public List<UserResponse> fetchAllUsers();

	public UserResponse createUser(UserRequest user);

	public UserResponse getUser(String id);

	public boolean updateUser(UserRequest user, String id);

	public void deleteUser(String id);
}
