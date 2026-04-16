package com.app.ecom.service;

import java.util.List;
import java.util.Optional;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.entity.User;

public interface UserService {

	public List<UserResponse> fetchAllUsers();

	public UserResponse createUser(UserRequest user);

	public UserResponse getUser(Long id);

	public boolean updateUser(UserRequest user, Long id);

	public void deleteUser(Long id);
}
