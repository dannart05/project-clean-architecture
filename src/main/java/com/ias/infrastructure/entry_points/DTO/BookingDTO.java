package com.ias.infrastructure.entry_points.DTO;

import com.ias.domain.model.StatusBooking;
import com.ias.domain.model.Ticket;
import jakarta.validation.Valid;

public class BookingDTO {
    private Integer id;
    private StatusBooking statusBooking;
    @Valid
    private TicketDTO ticket;

    public BookingDTO(Integer id, StatusBooking statusBooking, TicketDTO ticket) {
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

    public TicketDTO getTicket() {
        return ticket;
    }

    public void setTicket(TicketDTO ticket) {
        this.ticket = ticket;
    }
}
