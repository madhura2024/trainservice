package com.example.demo.repository;

import com.example.demo.model.train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface trainrepo extends JpaRepository<train, String> {
    // JpaRepository already provides CRUD methods
}
