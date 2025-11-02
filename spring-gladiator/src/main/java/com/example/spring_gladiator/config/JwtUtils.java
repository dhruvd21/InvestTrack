package com.example.spring_gladiator.config;

import java.util.Date;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtils {

    private final SecretKey secretKey = Keys.hmacShaKeyFor(
        "your_super_secret_key_which_is_long_enough_to_be_secure".getBytes()
    );


    // we are passing userId as an argument here because we dont have userId in userDetails class
    // but we need the userId for investmentInquiry and feedback in front end so our payload must contain
    // userId so that we can extract it in the front end
    public String generateToken(UserDetails userDetails, Long userId) {
        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority()
                .replace("ROLE_", "");
                
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .claim("role", role)
                .claim("id",userId)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .signWith(secretKey) 
                .compact();
    }

    
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }


    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUsername(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (Exception e) {
            return false; // Handles malformed/expired tokens gracefully
        }
    }

  
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
