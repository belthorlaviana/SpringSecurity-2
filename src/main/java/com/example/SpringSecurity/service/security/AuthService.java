package com.example.SpringSecurity.service.security;

import com.example.SpringSecurity.dto.auth.request.LoginRequest;
import com.example.SpringSecurity.dto.auth.request.RegisterRequest;
import com.example.SpringSecurity.dto.auth.response.AuthResponse;

public interface AuthService {
	
	public AuthResponse login(LoginRequest request);
	
	public AuthResponse register(	RegisterRequest request);
	
	

}
