package com.ias.infrastructure.entry_points;

import com.ias.domain.model.Booking;
import com.ias.domain.model.Flight;
import com.ias.domain.model.Ticket;
import com.ias.domain.model.User;
import com.ias.domain.usecase.BookingUseCase;
import com.ias.domain.usecase.FlightUseCase;
import com.ias.domain.usecase.TicketUseCase;
import com.ias.domain.usecase.UserUseCase;
import com.ias.infrastructure.entry_points.DTO.Response;
import com.ias.infrastructure.entry_points.DTO.TicketDTO;
import com.ias.infrastructure.mapper.TicketMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/airline/ticket")
public class TicketEntryPoint {
    private final TicketUseCase ticketUseCase;

    public TicketEntryPoint(TicketUseCase ticketUseCase) {
        this.ticketUseCase = ticketUseCase;
    }

    @PostMapping
    public Response createTicket(@RequestBody @Valid TicketDTO ticketDTO) {
        Ticket ticket = TicketMapper.fromDTOtoDomain(ticketDTO, ticketDTO.getFlight(), ticketDTO.getUser());
        Ticket ticketSaved = ticketUseCase.save(ticket);

        return new Response(ticketSaved, 200, "SUCCESS");
    }
}
