package com.example.SpringSecurity.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.repository.UserRepository;

/**
 * The Class UserServiceImpl.
 */
@Service
public class UserServiceImpl implements UserService {

	/** The user repository. */
	@Autowired
	private UserRepository userRepository;

	/**
	 * Find user byusername.
	 *
	 * @param userName the user name
	 * @return the optional
	 */
	@Override
	public Optional<User> findUserByusername(String userName) {

		return userRepository.findByUsername(userName);
	}

	/**
	 * Save.
	 *
	 * @param user the user
	 * @return the user
	 */
	@Override
	public User save(User user) {

		return userRepository.save(user);
	}

}
