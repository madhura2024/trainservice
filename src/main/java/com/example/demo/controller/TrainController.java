package com.example.demo.controller;
import com.example.demo.model.train;
import com.example.demo.service.trainservice;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trains")
public class TrainController {

    private final trainservice trainService;

    public TrainController(trainservice trainService) {
        this.trainService = trainService;
    }

    // Get all trains
    @GetMapping
    public List<train> getAllTrains() {
        return trainService.getAllTrains();
    }

    // Book a seat in a train
    @PostMapping("/book/{trainId}")
public String bookSeat(@PathVariable String trainId) {
    train bookedTrain = trainService.bookSeatInTrain(trainId);
    if (bookedTrain != null) {
        return "Seat booked successfully in train: " + bookedTrain.getTrainName()
                + " | Remaining seats: " + bookedTrain.getAvailableSeats();
    } else {
        return "No seats available or train not found.";
    }
}
}

