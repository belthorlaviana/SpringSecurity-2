package com.example.SpringSecurity.service.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

/**
 * The Class JwtServiceImpl.
 */
@Service
public class JwtServiceImpl implements JwtService {

	/** The Constant SECRET_KEY. */
	private static final String SECRET_KEY = "586E3272357538782F413F4428472B4B6250655368566B597033733676397924";

	/**
	 * Gets the token.
	 *
	 * @param user the user
	 * @return the token
	 */
	@Override
	public String getToken(UserDetails user) {

		return getToken(new HashMap<>(), user);
	}

	/**
	 * Gets the username from token.
	 *
	 * @param token the token
	 * @return the username from token
	 */
	@Override
	public String getUsernameFromToken(String token) {

		return getClaim(token, Claims::getSubject);
	}

	/**
	 * Checks if is token valid.
	 *
	 * @param token       the token
	 * @param userDetails the user details
	 * @return true, if is token valid
	 */
	@Override
	public boolean isTokenValid(String token, UserDetails userDetails) {

		final String username = getUsernameFromToken(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	/**
	 * Gets the claim.
	 *
	 * @param <T>            the generic type
	 * @param token          the token
	 * @param claimsResolver the claims resolver
	 * @return the claim
	 */
	@Override
	public <T> T getClaim(String token, Function<Claims, T> claimsResolver) {

		final Claims claims = getAllClaims(token);

		return claimsResolver.apply(claims);
	}

	/**
	 * Gets the token.
	 *
	 * @param extraClaims the extra claims
	 * @param user        the user
	 * @return the token
	 */
	private String getToken(Map<String, Object> extraClaims, UserDetails user) {

		long nowMillis = System.currentTimeMillis();
		Date now = new Date(nowMillis);
		Date exp = new Date(nowMillis + 1000 * 60 * 24); // 24 minutos de expiración

		return Jwts.builder()
		           .claims(extraClaims)
		           .subject(user.getUsername())
		           .issuedAt(now)
		           .expiration(exp)
		           .signWith(getKey())
		           .compact();
	}

	/**
	 * Gets the key.
	 *
	 * @return the key
	 */
	private SecretKey getKey() {

		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);

		return Keys.hmacShaKeyFor(keyBytes);
	}

	/**
	 * Gets the all claims.
	 *
	 * @param token the token
	 * @return the all claims
	 */
	private Claims getAllClaims(String token) {

		return Jwts.parser()
		           .verifyWith(getKey())
		           .build()
		           .parseSignedClaims(token)
		           .getPayload();
	}

	/**
	 * Gets the expiration.
	 *
	 * @param token the token
	 * @return the expiration
	 */
	private Date getExpiration(String token) {

		return getClaim(token, Claims::getExpiration);
	}

	/**
	 * Checks if is token expired.
	 *
	 * @param token the token
	 * @return true, if is token expired
	 */
	private boolean isTokenExpired(String token) {

		return getExpiration(token).before(new Date());
	}

}
