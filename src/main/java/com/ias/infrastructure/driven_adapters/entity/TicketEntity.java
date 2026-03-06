package com.ias.infrastructure.driven_adapters.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("TICKETS")
public class TicketEntity {
    @Id
    private Integer id;
    private String seatNumber;
    private String description;
    private Integer flightId;
    private Integer userId;

    public TicketEntity() {
    }

    public TicketEntity(Integer id, String seatNumber, String description, Integer flightId, Integer userId) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.description = description;
        this.flightId = flightId;
        this.userId = userId;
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

    public Integer getFlightId() {
        return flightId;
    }

    public void setFlightId(Integer flightId) {
        this.flightId = flightId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }
}
