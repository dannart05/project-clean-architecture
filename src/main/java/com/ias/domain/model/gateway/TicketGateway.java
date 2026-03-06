package com.ias.domain.model.gateway;

import com.ias.domain.model.Ticket;

import java.util.Optional;

public interface TicketGateway {
    Ticket save(Ticket ticket);
    Ticket findById(Integer id);
}
