package com.example.SpringSecurity.service.security;

import com.example.SpringSecurity.dto.auth.request.LoginRequest;
import com.example.SpringSecurity.dto.auth.request.RegisterRequest;
import com.example.SpringSecurity.dto.auth.response.AuthResponse;

/**
 * The Interface AuthService.
 */
public interface AuthService {
	
	/**
	 * Login.
	 *
	 * @param request the request
	 * @return the auth response
	 */
	public AuthResponse login(LoginRequest request);
	
	/**
	 * Register.
	 *
	 * @param request the request
	 * @return the auth response
	 */
	public AuthResponse register(	RegisterRequest request);
	
	

}
