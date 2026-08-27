package com.ecommerce.security;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import com.ecommerce.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private static final String SECRET_KEY =
			"my-super-secret-key-for-ecommerce-backend-jwt-authentication-2026";

	private final SecretKey key =
			Keys.hmacShaKeyFor(
					SECRET_KEY.getBytes(StandardCharsets.UTF_8));

	private final long expiration =
			1000 * 60 * 60;

	public String generateToken(User user) {

		return Jwts.builder()
				.subject(user.getEmail())
				.claim("userId", user.getId())
				.claim("role", user.getRole())
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+ expiration))
				.signWith(key)
				.compact();
	}

	public String extractEmail(String token) {

		return getClaims(token)
				.getSubject();
	}

	public boolean isTokenValid(String token) {

		try {

			Claims claims = getClaims(token);

			return claims.getExpiration()
					.after(new Date());

		} catch (Exception e) {

			return false;
		}
	}

	private Claims getClaims(String token) {

		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}