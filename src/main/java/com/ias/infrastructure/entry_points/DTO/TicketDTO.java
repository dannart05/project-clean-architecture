package com.ias.infrastructure.entry_points.DTO;

import com.ias.domain.model.Flight;
import com.ias.domain.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TicketDTO {
    private Integer id;
    @NotBlank(message = "Seat number is required")
    private String seatNumber;
    @Size(max=100, message = "Description must be max 100 characters")
    private String description;
    @NotNull(message = "Flight is required")
    private FlightDTO flight;
    @NotNull(message = "User is required")
    private UserDTO user;

    public TicketDTO(Integer id, String seatNumber, String description, FlightDTO flight, UserDTO user) {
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

    public FlightDTO getFlight() {
        return flight;
    }

    public void setFlight(FlightDTO flight) {
        this.flight = flight;
    }

    public UserDTO getUser() {
        return user;
    }

    public void setUser(UserDTO user) {
        this.user = user;
    }
}
