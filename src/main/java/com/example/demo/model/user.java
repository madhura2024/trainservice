package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import java.util.List;

@Entity
public class user {
    @Id
    private String userId;
    private String name;
    private String hashedPassword;

    @OneToMany(cascade = CascadeType.ALL)
    private List<ticket> ticketsBooked;

    public user() {}

    public user(String name, String hashedPassword, String userId, List<ticket> ticketsBooked) {
        this.name = name;
        this.hashedPassword = hashedPassword;
        this.userId = userId;
        this.ticketsBooked = ticketsBooked;
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }

    public void setHashedPassword(String hashedPassword) { this.hashedPassword = hashedPassword; }
    public String getHashedPassword() { return hashedPassword; }

    public void setTicketsBooked(List<ticket> ticketsBooked) { this.ticketsBooked = ticketsBooked; }
    public List<ticket> getTicketsBooked() { return ticketsBooked; }

    public void setUserId(String userId) { this.userId = userId; }
    public String getUserId() { return userId; }
}
