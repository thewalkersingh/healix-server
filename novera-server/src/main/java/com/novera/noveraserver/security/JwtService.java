package com.novera.noveraserver.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
	
	@Value("${app.jwt.secret}")
	private String jwtSecret;
	
	@Value("${app.jwt.expiration}")
	private long jwtExpiration;
	
	private SecretKey getSigningKey() {
		byte[] keyBytes = jwtSecret.getBytes();
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String generateToken(String username) {
		return Jwts.builder()
					  .subject(username)
					  .issuedAt(new Date())
					  .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
					  .signWith(getSigningKey())
					  .compact();
		
	}
	
	public String extractUsername(String token) {
		return parseClaims(token).getSubject();
	}
	
	public boolean validateToken(String token, String username) {
		return (extractUsername(token).equals(username) && !isTokenExpired(token));
	}
	
	private boolean isTokenExpired(String token) {
		return parseClaims(token).getExpiration().before(new Date());
	}
	
	private Claims parseClaims(String token) {
		return Jwts.parser()
					  .verifyWith(getSigningKey())
					  .build()
					  .parseSignedClaims(token)
					  .getPayload();
	}
	
}