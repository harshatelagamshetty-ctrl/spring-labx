package com.example.SpringSecurity.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtUtils {
    @Value("${jwt.secret}")
    private String secret;

    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .signWith(getSecretKey())
                .expiration(new Date(System.currentTimeMillis()))
                .issuedAt(new Date())
                .subject(userDetails.getUsername())
                .compact();
    }

    public Claims extractClaimsJws(String token) {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build().parseSignedClaims(token).getPayload();
    }

    public SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String extractUsernameFromToken(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload().getSubject();
    }

    public boolean validateJwt(UserDetails userDetails,String token){
        String username = extractUsernameFromToken(token);

        return username.equals(userDetails.getUsername())
                && !extractClaimsJws(token).getExpiration().before(new Date());
    }

}
