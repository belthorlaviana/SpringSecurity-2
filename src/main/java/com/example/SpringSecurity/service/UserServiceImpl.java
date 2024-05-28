package com.example.SpringSecurity.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.User;

import jakarta.annotation.PostConstruct;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private PasswordEncoder encoder;

    private List<User> users = new ArrayList<>();

    @PostConstruct
    public void init() {
    	
        users.add(new User(1L, "testuser", "testuser@example.com",encoder.encode("password")));
        users.add(new User(2L, "Beltran", "beltran@example.com", encoder.encode("tururu_@")));
        users.add(new User(3L, "Nerea", "Nerea@example.com", encoder.encode("hola_que_ase")));
        users.add(new User(4L, "Andres", "Andres@example.com", encoder.encode("contraseno")));
        users.add(new User(5L, "Josefina", "Josefina@example.com", encoder.encode("purupuppu_79@")));
    }
	
	
	@Override
	public Optional<User> getUserByUsername(String username) {
		
		return users.stream().filter(user -> user.getUsername().equals(username)).findFirst();
	}

	@Override
	public Optional<User> getUserByEmail(String email) {
		
		return users.stream().filter(user -> user.getEmail().equals(email)).findFirst();
	}

	@Override
	public Optional<User> getUserById(Long id) {
		return users.stream().filter(user -> user.getId().equals(id)).findFirst();
	}

	@Override
	public List<User> getAllUsers() {

		return new ArrayList<>(users);
	}

}
