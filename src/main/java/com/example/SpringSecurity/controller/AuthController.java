package com.example.SpringSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.dto.auth.request.LoginRequest;
import com.example.SpringSecurity.dto.auth.request.RegisterRequest;
import com.example.SpringSecurity.dto.auth.response.AuthResponse;
import com.example.SpringSecurity.service.security.AuthService;

/**
 * The Class AuthController.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

	/** The auth service. */
	@Autowired
	private AuthService authService;
	
	
	/**
	 * Login.
	 *
	 * @param request the request
	 * @return the response entity
	 */
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

		return ResponseEntity.ok(authService.login(request));
	}
	
	/**
	 * Register.
	 *
	 * @param request the request
	 * @return the response entity
	 */
	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

		return ResponseEntity.ok(authService.register(request));
	}
}
