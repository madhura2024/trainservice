package com.example.demo;

import com.example.demo.model.train;
import com.example.demo.model.user;
import com.example.demo.service.trainservice;
import com.example.demo.service.userservice;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.net.URL;
import java.util.List;

@Component
public class SeedData implements CommandLineRunner {

    private final trainservice trainService;
    private final userservice userService;

    public SeedData(trainservice trainService, userservice userService) {
        this.trainService = trainService;
        this.userService = userService;
    }

    @Override
    public void run(String... args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Load trains.json from resources
        URL trainsUrl = getClass().getClassLoader().getResource("trains.json");
        if (trainsUrl != null) {
            File trainsFile = new File(trainsUrl.toURI());
            List<train> trains = mapper.readValue(trainsFile, new TypeReference<List<train>>() {});
            for (train t : trains) {
                trainService.addNewTrain(t);
            }
            System.out.println("✅ Trains loaded into database.");
        } else {
            System.out.println("⚠️ trains.json not found in resources. Skipping train seed.");
        }

        // Load users.json from resources
        URL usersUrl = getClass().getClassLoader().getResource("users.json");
        if (usersUrl != null) {
            File usersFile = new File(usersUrl.toURI());
            List<user> users = mapper.readValue(usersFile, new TypeReference<List<user>>() {});
            for (user u : users) {
                userService.signup(u);
            }
            System.out.println("✅ Users loaded into database.");
        } else {
            System.out.println("⚠️ users.json not found in resources. Skipping user seed.");
        }
    }
}
