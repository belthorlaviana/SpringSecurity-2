package com.example.SpringSecurity.config.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * The Class SecurityConfig.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	/**
	 * The jwt authentication filter.
	 */
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;

	/**
	 * The auth provider.
	 */
	@Autowired
	private AuthenticationProvider authProvider;

	/**
	 * L es peticiones a los endpoint /auth/** y sus hijos no necesitan estar
	 * autenticados para acceder a los recursos el resto de peticiones a los
	 * endpoint se necesita estar autenticado para acceder a los recursos
	 * <p>
	 * Para todas las peticiones se ejecuta primero el filtro
	 * ".addFilterBefore(jwtAuthenticationFilter,
	 * UsernamePasswordAuthenticationFilter.class)"
	 *
	 * @param http the http
	 * @return the security filter chain
	 * @throws Exception the exception
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(authorizeRequests -> authorizeRequests.requestMatchers("/auth/**")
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
