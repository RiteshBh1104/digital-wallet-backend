package com.wallet.config;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.wallet.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JwtService {

	@Value("${jwt.secret}")
	private String secret;

	@Value("${jwt.expiration}")
	private long jwtExpiration;

	public String generateToken(Authentication authentication) {

	    CustomUserDetails customUserDetails =
	            (CustomUserDetails) authentication.getPrincipal();

	    User user = customUserDetails.getUser();

	    Date now = new Date();
	    Date expiry = new Date(now.getTime() + jwtExpiration);

	    return Jwts.builder()
	            .setSubject(user.getEmail())
	            .claim("role", user.getRole().name())
	            .setIssuedAt(now)
	            .setExpiration(expiry)
	            .signWith(getSecretKey(), SignatureAlgorithm.HS256)
	            .compact();
	}

	public Long getJwtExpiration() {
		return jwtExpiration;
	}

	private SecretKey getSecretKey() {
	    return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	/*
	 * extractUsername()
	 * 
	 * extractClaim()
	 * 
	 * extractExpiration()
	 * 
	 * isTokenExpired()
	 * 
	 * validateToken()
	 */

	public Claims extractClaim(String token) {

	    return Jwts.parserBuilder()
	            .setSigningKey(getSecretKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody();
	}

	public String extractUsername(String token) {
	    return extractClaim(token).getSubject();
	}
	
//	We use Date because JJWT's API returns JWT time-based claims (exp, iat, etc.)
//	as java.util.Date. Using LocalDate or LocalDateTime would require unnecessary conversion.
	public Date extractExpiration(String token) {
	    return extractClaim(token).getExpiration();
	}
	
	public boolean isTokenExpired(String token) {
	    return extractExpiration(token).before(new Date());
	}

	public boolean validateToken(String token, UserDetails userDetails) {

	    String username = extractUsername(token);

	    return username.equals(userDetails.getUsername())
	            && !isTokenExpired(token);
	}
	

}