package com.example.SpringSecurity.service;

import java.util.Optional;

import com.example.SpringSecurity.entity.User;

public interface UserService {

	Optional<User> findUserByusername(String userName);
	
	User save(User user);
	
}
