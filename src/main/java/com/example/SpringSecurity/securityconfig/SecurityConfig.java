package com.example.SpringSecurity.securityconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private  JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Autowired
	private  AuthenticationProvider authProvider;
	

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.authorizeHttpRequests(authorizeRequests -> authorizeRequests.requestMatchers("/auth/**")
				.permitAll()
				.anyRequest()
				.authenticated())
		.sessionManagement(sessionManager -> {
				sessionManager.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
				})
        .authenticationProvider(authProvider)
        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
		.csrf(csrf -> csrf.disable()); // Disable CSRF for simplicity

		return http.build();
	}
}
