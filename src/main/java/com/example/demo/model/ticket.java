package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ticket {
    @Id
    private String ticketId;
    private String trainId;
    private String seatNumber;

    public ticket() {}

    public ticket(String ticketId, String trainId, String seatNumber) {
        this.ticketId = ticketId;
        this.trainId = trainId;
        this.seatNumber = seatNumber;
    }

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }

    public String getTrainId() { return trainId; }
    public void setTrainId(String trainId) { this.trainId = trainId; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
