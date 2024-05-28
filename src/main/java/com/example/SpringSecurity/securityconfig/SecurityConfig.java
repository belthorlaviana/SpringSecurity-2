package com.example.SpringSecurity.securityconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig  {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); 
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(authorizeRequests -> 
			authorizeRequests
				.requestMatchers("/api/users/**")
				.authenticated()
				.anyRequest()
				.permitAll())
			.httpBasic(Customizer.withDefaults())
			.csrf(csrf -> csrf.disable()); // Disable CSRF for simplicity

		return http.build();
	}
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails user1 = User.withUsername("user1")
            .password(passwordEncoder().encode("user1Pass"))
            .roles("USER")
            .build();
        UserDetails user2 = User.withUsername("user2")
            .password(passwordEncoder().encode("user2Pass"))
            .roles("USER")
            .build();
        UserDetails admin = User.withUsername("admin")
            .password(passwordEncoder().encode("adminPass"))
            .roles("ADMIN")
            .build();
        return new InMemoryUserDetailsManager(user1, user2, admin);
    }
}

/*
 authorizeRequests -> authorizeRequests.requestMatchers("/api/users/**").authenticated().anyRequest().permitAll()
Dentro del Consumer, estas son las reglas de autorización que se están configurando:
    .requestMatchers("/api/users/**"): Indica que estas reglas de autorización se aplican solo a las solicitudes que coinciden con el patrón /api/users/**.
    .authenticated(): Requiere que las solicitudes coincidentes estén autenticadas, lo que significa que los usuarios deben iniciar sesión para acceder a ellas.
    .anyRequest().permitAll(): Permite que todas las demás solicitudes (que no coinciden con /api/users/**) se realicen sin autenticación.


.httpBasic(Customizer.withDefaults())
Configura la autenticación básica HTTP. httpBasic() indica que se debe utilizar la autenticación básica. Customizer.withDefaults() es un método estático que aplica configuraciones predeterminadas a la autenticación básica.


.csrf(csrf -> csrf.disable())
Deshabilita la protección CSRF (Cross-Site Request Forgery) para simplificar la configuración en un entorno de prueba. CSRF es un ataque que explota la confianza de un usuario autenticado en una aplicación web, por lo que normalmente se activa la protección CSRF en entornos de producción.
 */

