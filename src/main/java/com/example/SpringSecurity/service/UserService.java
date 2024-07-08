package com.example.SpringSecurity.service;

import java.util.Optional;

import com.example.SpringSecurity.entity.User;

/**
 * The Interface UserService.
 */
public interface UserService {

	/**
	 * Find user byusername.
	 *
	 * @param userName the user name
	 * @return the optional
	 */
	Optional<User> findUserByusername(String userName);

	/**
	 * Save.
	 *
	 * @param user the user
	 * @return the user
	 */
	User save(User user);

}
