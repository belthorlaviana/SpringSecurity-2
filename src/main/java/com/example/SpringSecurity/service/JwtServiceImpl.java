package com.example.SpringSecurity.service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.example.SpringSecurity.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServiceImpl implements JwtService {
	
	private static final String SECRET_KEY="586E3272357538782F413F4428472B4B6250655368566B597033733676397924";

	
	
	
	@Override
	public String getToken(UserDetails user) {

		return getToken(new HashMap<>(),user );
	}
	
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
	
	private Key getKey() {
		
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);

		return Keys.hmacShaKeyFor(keyBytes);
	}

//    public String getUsernameFromToken(String token) {
//        return getClaim(token, Claims::getSubject);
//    }
//    
//    public boolean isTokenValid(String token, UserDetails userDetails) {
//        final String username=getUsernameFromToken(token);
//        return (username.equals(userDetails.getUsername())&& !isTokenExpired(token));
//    }
    
    





}
