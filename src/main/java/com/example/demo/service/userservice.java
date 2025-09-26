package com.example.demo.service;

import com.example.demo.model.user;
import com.example.demo.model.ticket;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.ticketrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userservice {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ticketrepo ticketRepo;

    // Signup
    public void signup(user u) {
        userRepo.save(u);
        System.out.println("Successfully signed up !!!");
    }

    // Login
    public user login(String name, String hashedPassword) {
        user u = userRepo.findByUsername(name);
        if (u != null && u.getHashedPassword().equals(hashedPassword)) {
            System.out.println("Login successful for: " + u.getName());
            return u;
        }
        System.out.println("Login failed: invalid name or password.");
        return null;
    }

    // Find user by userId
    public user findByUserId(Long userId) {
    return userRepo.findById(userId).orElse(null);
}

    // Book ticket
    public void bookTicket(user u, String trainId, String seatNumber) {
        if (u == null) {
            System.out.println("User must be logged in to book a ticket.");
            return;
        }
        String ticketId = "TK" + (1000 + (int)(Math.random() * 9000));
        ticket newTicket = new ticket(ticketId, trainId, seatNumber);
        u.getTicketsBooked().add(newTicket);
        userRepo.save(u);
        ticketRepo.save(newTicket);
        System.out.println("Ticket booked successfully! Ticket ID: " + ticketId);
    }

    // View booked tickets
    public void viewBookedTickets(user u) {
        if (u == null) {
            System.out.println("User must be logged in to view tickets.");
            return;
        }
        List<ticket> tickets = u.getTicketsBooked();
        if (tickets.isEmpty()) {
            System.out.println("No tickets booked for: " + u.getName());
            return;
        }
        System.out.println("Tickets booked by " + u.getName() + ":");
        for (ticket t : tickets) {
            System.out.println("Ticket ID: " + t.getTicketId() +
                               ", Train ID: " + t.getTrainId() +
                               ", Seat: " + t.getSeatNumber());
        }
    }
}
