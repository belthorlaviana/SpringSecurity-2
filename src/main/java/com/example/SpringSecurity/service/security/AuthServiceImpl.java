package com.example.SpringSecurity.service.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.dto.auth.request.LoginRequest;
import com.example.SpringSecurity.dto.auth.request.RegisterRequest;
import com.example.SpringSecurity.dto.auth.response.AuthResponse;
import com.example.SpringSecurity.entity.User;
import com.example.SpringSecurity.enums.Role;
import com.example.SpringSecurity.service.UserService;

/**
 * The Class AuthServiceImpl.
 */
@Service
public class AuthServiceImpl implements AuthService {

	/** The user service. */
	@Autowired
	private UserService userService;

	/** The jwt service. */
	@Autowired
	private JwtService jwtService;

	/** The password encoder. */
	@Autowired
	private PasswordEncoder passwordEncoder;

	/** The authentication manager. */
	@Autowired
	private AuthenticationManager authenticationManager;

	/**
	 * El método login usa el AuthenticationManager para autenticar a los usuarios
	 * basándose en la configuración definida en la clase AuthenticationConfig, en
	 * esa clase el bean AuthenticationManager delega en el bean
	 * AuthenticationProvider, que es el que se encarga del proceso de login, si
	 * todo esta bien retorna el Authentication auth y si va mal saltará una
	 * excepcion.
	 *
	 * @param request the request
	 * @return the auth response
	 */
	@Override
	public AuthResponse login(LoginRequest request) {

		Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
		        request.getUsername(), request.getPassword()));
		UserDetails user = userService.findUserByusername(request.getUsername())
		                              .orElseThrow();

		return AuthResponse.builder().token(jwtService.getToken(user)).build();
	}

	/**
	 * Register.
	 *
	 * @param request the request
	 * @return the auth response
	 */
	@Override
	public AuthResponse register(RegisterRequest request) {

		User user = User.builder()
		                .username(request.getUsername())
		                .password(passwordEncoder.encode(request.getPassword()))
		                .firstName(request.getFirstName())
		                .lastName(request.getLastName())
		                .country(request.getCountry())
		                .role(Role.USER)
		                .build();

		userService.save(user);

		return AuthResponse.builder().token(jwtService.getToken(user)).build();
	}
}
