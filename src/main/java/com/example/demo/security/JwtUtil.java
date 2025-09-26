package com.example.demo.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Secret key for signing the token (keep this safe!)
    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token validity (15 minutes for access token)
    private final long jwtExpirationMs = 15 * 60 * 1000;

    // 1. Generate a token
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)                          // put username inside token
                .setIssuedAt(new Date())                       // issue time
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs)) // expiry
                .signWith(secretKey)                           // sign with secret key
                .compact();
    }

    // 2. Get username from token
    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // 3. Validate token (check signature & expiry)
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token); // if invalid → exception
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
