package com.FinanceDataProcessingSystem.app.jwt;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String SECRET = "mysecretkey1234567890abcdefghijklmnopqr";

	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}

	public String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(getSigningKey())
				.compact();
	}

	public String extractUsername(String token) {
		try {
			return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody()
					.getSubject();
		} catch (Exception e) {
			throw new RuntimeException("Invalid token: " + e.getMessage());
		}
	}

	public boolean validateToken(String token) {
		try {
			Date expiration = Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token)
					.getBody().getExpiration();
			return !expiration.before(new Date());
		} catch (Exception e) {
			return false;
		}
	}
}
