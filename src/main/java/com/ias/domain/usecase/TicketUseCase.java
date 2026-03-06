package com.ias.domain.usecase;

import com.ias.domain.model.Ticket;
import com.ias.domain.model.gateway.TicketGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TicketUseCase {
    private static final Logger log = LoggerFactory.getLogger(TicketUseCase.class);
    private final TicketGateway ticketGateway;

    public TicketUseCase(TicketGateway ticketGateway) {
        this.ticketGateway = ticketGateway;
    }

    public Ticket save(Ticket ticket){
        log.info("Guardando vuelo: {}", ticket);
        return ticketGateway.save(ticket);
    }
    public Ticket finById(Integer id) {
        log.info("Busncando vuelo con id: {}", id);
        return ticketGateway.findById(id);
    }
}
