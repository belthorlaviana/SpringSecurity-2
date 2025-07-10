package com.example.SpringSecurity.config.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.SpringSecurity.service.UserService;

/**
 * The Class AuthenticationConfig.
 */
@Configuration
public class AuthenticationConfig {

	/** The user service. */
	@Autowired
	private UserService userService;

	/**
	 * Authentication manager.
	 *
	 * @param config the config
	 * @return the authentication manager
	 * @throws Exception the exception
	 */
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
	        throws Exception {
		return config.getAuthenticationManager();
	}

	/**
	 * Authentication provider.
	 *
	 * @return the authentication provider
	 */
	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		authenticationProvider.setUserDetailsService(userDetailService());
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		return authenticationProvider;
	}

	/**
	 * Password encoder.
	 *
	 * @return the password encoder
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * User detail service.
	 * En Spring Security, el proceso de autenticación se gestiona de la siguiente manera:
     * 1-Ingreso de Credenciales: Cuando un usuario intenta autenticarse, 
     * proporciona su nombre de usuario y contraseña a través de un formulario de inicio de sesión o algún otro mecanismo de autenticación.
     * 2-Proceso de Autenticación: Spring Security intercepta estas credenciales y las envía al proceso de autenticación. 
     * Durante este proceso, el nombre de usuario proporcionado se utiliza para cargar los detalles del usuario.
     * 3-Invocación de UserDetailsService: Spring Security utiliza una implementación de la interfaz UserDetailsService para recuperar la información del usuario. 
     * Esta interfaz define un único método: UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
     * El parámetro username en este método es el nombre de usuario que el usuario proporcionó durante el inicio de sesión.
     * 4-Implementación Personalizada: En tu configuración, has definido un @Bean que proporciona una implementación de UserDetailsService utilizando una expresión lambda:
     * return username -> userService.findUserByusername(username)
     *                            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
     * 5-Aquí, la expresión lambda username -> ... es una implementación del método loadUserByUsername(String username). 
     * El parámetro username en la lambda corresponde al nombre de usuario proporcionado por el usuario durante el inicio de sesión.
     * 6-Flujo de Datos: Cuando un usuario intenta autenticarse, Spring Security toma el nombre de usuario proporcionado y lo pasa al método loadUserByUsername. 
     * En tu caso, este método es implementado por la expresión lambda que has definido. 
     * Por lo tanto, el valor de username en la lambda es directamente el nombre de usuario ingresado por el usuario.                           
	 *
	 * @return the user details service
	 */
	@Bean
	public UserDetailsService userDetailService() {
		return username -> userService.findUserByusername(username)
		                              .orElseThrow(() -> new UsernameNotFoundException(
		                                      "User not fournd"));
	}
}
