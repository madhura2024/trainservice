package com.example.demo.model;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class refreshtoken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tokenHash;

    private Instant expiresAt;

    private boolean revoked = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private user user;

    public refreshtoken() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTokenHash() { return tokenHash; }
    public void setTokenHash(String tokenHash) { this.tokenHash = tokenHash; }

    public Instant getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }

    public boolean isRevoked() { return revoked; }
    public void setRevoked(boolean revoked) { this.revoked = revoked; }

    public user getUser() { return user; }
    public void setUser(user user) { this.user = user; }
}  