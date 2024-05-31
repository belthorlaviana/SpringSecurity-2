package com.example.SpringSecurity.service;

import com.example.SpringSecurity.entity.User;

public interface JwtService {

	String getToken(User user);
}
