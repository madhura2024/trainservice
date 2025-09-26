// package com.example.demo.service;
 package com.example.demo.service;

import com.example.demo.model.refreshtoken;
import com.example.demo.model.user;
import com.example.demo.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class refreshtokenservice {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    // how long tokens last (e.g., 7 days)
    private final long refreshTokenValidity = 7 * 24 * 60 * 60; // seconds

    // 1. Create and save a new refresh token
    public refreshtoken createRefreshToken(user user) { 
        refreshtoken token = new refreshtoken();
        token.setUser(user);

        // generate random token string
        String tokenValue = UUID.randomUUID().toString();

        // for now store directly (later we can hash for security)
        token.setTokenHash(tokenValue);

        // set expiry date
        token.setExpiresAt(Instant.now().plusSeconds(refreshTokenValidity));

        return refreshTokenRepository.save(token);
    }

    // 2. Find a token by value
    public Optional< refreshtoken > findByToken(String token) {
        return refreshTokenRepository.findByTokenHash(token);
    }

    // 3. Verify if token is still valid
    public boolean isTokenValid(refreshtoken token) {
        return !token.isRevoked() && token.getExpiresAt().isAfter(Instant.now());
    }

    // 4. Revoke a token (logout)
    public void revokeToken(refreshtoken token) {
        token.setRevoked(true);
        refreshTokenRepository.save(token);
    }
}
 