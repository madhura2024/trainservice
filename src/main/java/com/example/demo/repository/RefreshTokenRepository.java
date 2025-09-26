package com.example.demo.repository;

import com.example.demo.model.refreshtoken;
import com.example.demo.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<refreshtoken, Long> {
    Optional<refreshtoken> findByTokenHash(String tokenHash);
    void deleteByUser(user u); // delete refresh tokens for a user
}
