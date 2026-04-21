package com.user.microservice.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.user.microservice.dto.AddressRequest;
import com.user.microservice.dto.AddressResponse;
import com.user.microservice.dto.UserRequest;
import com.user.microservice.dto.UserResponse;
import com.user.microservice.entity.Address;
import com.user.microservice.entity.User;
import com.user.microservice.repository.UserRepository;
import com.user.microservice.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	// Constructor injection
	public UserServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public List<UserResponse> fetchAllUsers() {
		return userRepository.findAll().stream().map(user -> mapUserToUserResponse(user)).collect(Collectors.toList());
	}

	@Override
	public UserResponse createUser(UserRequest userRequest) {
		return mapUserToUserResponse(userRepository.save(mapUserRequestToUser(userRequest)));
	}

	@Override
	public UserResponse getUser(String id) {
		return mapUserToUserResponse(userRepository.findById(id).get());
	}

	@Override
	public boolean updateUser(UserRequest userRequest, String id) {
		return userRepository.findById(id).map(existingUser -> {
			existingUser.setFirstName(userRequest.getFirstName());
			existingUser.setLastName(userRequest.getLastName());
			userRepository.save(existingUser);
			return true;
		}).orElse(false);

	}

	@Override
	public void deleteUser(String id) {
		userRepository.deleteById(id);
	}

	User mapUserRequestToUser(UserRequest userRequest) {
		User user = new User();
		user.setFirstName(userRequest.getFirstName());
		user.setLastName(userRequest.getLastName());
		user.setEmail(userRequest.getEmail());
		user.setPhone(userRequest.getPhone());
		user.setAddress(mapAddressRequestToAddress(userRequest.getAddressRequest()));
		return user;
	}

	Address mapAddressRequestToAddress(AddressRequest addressRequest) {
		Address address = new Address();
		address.setStreet(addressRequest.getStreet());
		address.setCity(addressRequest.getCity());
		address.setCountry(addressRequest.getCountry());
		address.setState(addressRequest.getState());
		address.setZipcode(addressRequest.getZipcode());
		return address;
	}

	UserResponse mapUserToUserResponse(User user) {
		UserResponse userResponse = new UserResponse();
		userResponse.setId(user.getId());
		userResponse.setFirstName(user.getFirstName());
		userResponse.setLastName(user.getLastName());
		userResponse.setRole(user.getRole());
		userResponse.setEmail(user.getEmail());
		userResponse.setPhone(user.getPhone());
		userResponse.setAddressResponse(mapAddressToAddressResponse(user.getAddress()));
		return userResponse;
	}

	AddressResponse mapAddressToAddressResponse(Address address) {
		AddressResponse addressResponse = new AddressResponse();
		addressResponse.setId(address.getId());
		addressResponse.setStreet(address.getStreet());
		addressResponse.setCity(address.getCity());
		addressResponse.setState(address.getState());
		addressResponse.setCountry(address.getCountry());
		addressResponse.setZipcode(address.getZipcode());
		return addressResponse;
	}
}
