package com.example.demo;
import com.example.demo.model.ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ticketrepo extends JpaRepository<ticket, String> {
    // No additional methods needed for now
}
