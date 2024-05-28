package com.example.SpringSecurity.service;

import java.util.List;
import java.util.Optional;

import com.example.SpringSecurity.entity.User;

public interface UserService {

	Optional<User> getUserByUsername(String username);
	
	Optional<User> getUserByEmail(String email);
	
	Optional<User> getUserById(Long id);
	
	List<User> getAllUsers();
}
