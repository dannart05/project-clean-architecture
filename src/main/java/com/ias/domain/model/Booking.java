package com.ias.domain.model;

public class Booking {
    private Integer id;
    private StatusBooking statusBooking;
    private Ticket ticket;

    public Booking(Integer id, StatusBooking statusBooking, Ticket ticket) {
        this.id = id;
        this.statusBooking = statusBooking;
        this.ticket = ticket;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public StatusBooking getStatusBooking() {
        return statusBooking;
    }

    public void setStatusBooking(StatusBooking statusBooking) {
        this.statusBooking = statusBooking;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
