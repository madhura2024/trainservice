package com.example.demo.service;

import com.example.demo.model.user;
import com.example.demo.model.refreshtoken;
import com.example.demo.repository.RefreshTokenRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    // Create a refresh token
    public refreshtoken createRefreshToken(user u) {
        refreshtoken rt = new refreshtoken();
        rt.setUser(u);
        rt.setTokenHash(UUID.randomUUID().toString()); // random token
        rt.setExpiresAt(Instant.now().plusSeconds(60*60*24*7)); // 7 days
        refreshTokenRepository.save(rt);
        return rt;
    }

    // Simple login (no JWT yet)
    public user login(String username, String password) {
        user u = userRepository.findByUsername(username);
        if (u != null && u.getHashedPassword().equals(password)) { // beginner: plain password
            return u;
        }
        return null;
    }
}
