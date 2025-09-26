package com.example.demo;
import com.example.demo.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userrepo extends JpaRepository<user, String> {
    // Optional: you could add a method to find by name if needed
    user findByName(String name);
}
