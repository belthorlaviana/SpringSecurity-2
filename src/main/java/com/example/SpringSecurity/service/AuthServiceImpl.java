package com.example.SpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.dto.auth.request.LoginRequest;
import com.example.SpringSecurity.dto.auth.request.RegisterRequest;
import com.example.SpringSecurity.dto.auth.response.AuthResponse;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.enums.Role;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@Override
	public AuthResponse login(LoginRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public AuthResponse register(RegisterRequest request) {
		
		User user=User.builder()
				.username(request.getUsername())
				.password(passwordEncoder.encode(request.getPassword()))
				.firstName(request.getFirstName())
				.lastName(request.getLastName())
				.country(request.getCountry())
				.role(Role.USER)
				.build();
	
		userService.save(user);
				
		return AuthResponse
				.builder()
				.token(jwtService.getToken(user))
				.build();
	}

}
