package com.example.demo.service;

import com.example.demo.model.train;
import com.example.demo.repository.trainrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class trainservice {

    @Autowired
    private trainrepo trainRepo;

    // Add new train — clear cache when new train is added
    @CacheEvict(value = "trains", allEntries = true)
    public void addNewTrain(train t) {
        trainRepo.save(t);
        System.out.println("Train added: " + t.getTrainName());
    }

    // Show all trains (console output, no cache)
    public void showAllTrains() {
        List<train> trainList = trainRepo.findAll();
        if (trainList.isEmpty()) {
            System.out.println("No trains available.");
            return;
        }

        System.out.println("Available Trains:");
        for (train t : trainList) {
            System.out.println("Train ID: " + t.getTrainId() +
                               ", Name: " + t.getTrainName() +
                               ", Source: " + t.getSource() +
                               ", Destination: " + t.getDestination() +
                               ", Departure: " + t.getDepartureTime() +
                               ", Seats Available: " + t.getAvailableSeats());
        }
    }

    // Get all trains — cached
    @Cacheable(value = "trains")
    public List<train> getAllTrains() {
        System.out.println("Fetching all trains from DB (not cache)...");
        return trainRepo.findAll();
    }

    // Search train by ID — cached
    @Cacheable(value = "train", key = "#trainId")
    public train searchTrainById(String trainId) {
        System.out.println("Fetching train " + trainId + " from DB (not cache)...");
        Optional<train> t = trainRepo.findById(trainId);
        return t.orElse(null);
    }

    // Book a seat — updates cache after booking
    @CachePut(value = "train", key = "#trainId")
    public train bookSeatInTrain(String trainId) {
        train foundTrain = searchTrainById(trainId);
        if (foundTrain != null && foundTrain.bookSeat()) {
            trainRepo.save(foundTrain); // update availableSeats
            System.out.println("Seat booked in train: " + foundTrain.getTrainName());
            return foundTrain;
        }
        System.out.println("No seats available or train not found for ID: " + trainId);
        return null;
    }
}
