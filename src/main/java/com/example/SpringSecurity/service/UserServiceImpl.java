package com.example.SpringSecurity.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public Optional<User> findUserByusername(String userName) {

		return userRepository.findByUsername(userName);
	}

	@Override
	public User save(User user) {

		return userRepository.save(user);
	}

}
