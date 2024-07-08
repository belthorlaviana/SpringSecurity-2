package com.example.SpringSecurity.service.security;

import java.util.function.Function;
import org.springframework.security.core.userdetails.UserDetails;
import io.jsonwebtoken.Claims;

/**
 * The Interface JwtService.
 */
public interface JwtService {

	/**
	 * Gets the token.
	 *
	 * @param user the user
	 * @return the token
	 */
	String getToken(UserDetails user);

	/**
	 * Gets the username from token.
	 *
	 * @param token the token
	 * @return the username from token
	 */
	String getUsernameFromToken(String token);

	/**
	 * Checks if is token valid.
	 *
	 * @param token       the token
	 * @param userDetails the user details
	 * @return true, if is token valid
	 */
	boolean isTokenValid(String token, UserDetails userDetails);

	/**
	 * Gets the claim.
	 *
	 * @param <T>            the generic type
	 * @param token          the token
	 * @param claimsResolver the claims resolver
	 * @return the claim
	 */
	<T> T getClaim(String token, Function<Claims, T> claimsResolver);

}
