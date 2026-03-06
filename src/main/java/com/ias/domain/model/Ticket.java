package com.ias.domain.model;

import java.util.Date;

public class Ticket {
    private Integer id;
    private String seatNumber;
    private String description;
    private Flight flight;
    private User user;

    public Ticket(Integer id, String seatNumber, String description, Flight flight, User user) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.description = description;
        this.flight = flight;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
