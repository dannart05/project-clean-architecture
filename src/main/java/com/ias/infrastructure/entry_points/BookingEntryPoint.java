package com.ias.infrastructure.entry_points;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ias.domain.model.Booking;
import com.ias.domain.model.Flight;
import com.ias.domain.model.StatusBooking;
import com.ias.domain.model.Ticket;
import com.ias.domain.usecase.BookingUseCase;
import com.ias.domain.usecase.TicketUseCase;
import com.ias.infrastructure.driven_adapters.repository.FlightRepositoryImp;
import com.ias.infrastructure.entry_points.DTO.BookingDTO;
import com.ias.infrastructure.entry_points.DTO.Response;
import com.ias.infrastructure.entry_points.DTO.TicketDTO;
import com.ias.infrastructure.mapper.BookingMapper;
import com.ias.infrastructure.mapper.TicketMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/airline/booking")
public class BookingEntryPoint {
    ObjectMapper mapper = new ObjectMapper();
    private static final Logger log = LoggerFactory.getLogger(FlightRepositoryImp.class);
    private final BookingUseCase bookingUseCase;
    private final TicketUseCase ticketUseCase;

    public BookingEntryPoint(BookingUseCase bookingUseCase, TicketUseCase ticketUseCase) {
        this.bookingUseCase = bookingUseCase;
        this.ticketUseCase = ticketUseCase;
    }

    @PostMapping
    public Response createBooking(@RequestBody @Valid BookingDTO bookingDTO){
        Booking booking = BookingMapper.fromDTOtoDomain(bookingDTO, bookingDTO.getTicket(), bookingDTO.getTicket().getFlight(), bookingDTO.getTicket().getUser());
        Booking bookingSaved = bookingUseCase.save(booking);

        return new Response(bookingSaved, 200, "SUCCESS");
    }

    @PutMapping("/{id}")
    public Response updateBooking(@PathVariable Integer id, @RequestBody @Valid BookingDTO bookingDTO){
        Booking booking = BookingMapper.fromDTOtoDomain(bookingDTO, bookingDTO.getTicket(), bookingDTO.getTicket().getFlight(), bookingDTO.getTicket().getUser());
        booking.setId(id);
        Booking bookingSaved = bookingUseCase.update(booking);

        return new Response(bookingSaved, 200, "SUCCESS");
    }

    @PatchMapping("/{id}/cancel")
    public Response cancelBooking(@PathVariable Integer id){
        Booking bookingCancelled = bookingUseCase.cancel(id);

        return new Response(bookingCancelled, 200, "SUCCESS");
    }

    @GetMapping("/{id}")
    public Response findById(@PathVariable Integer id){
        Booking booking = bookingUseCase.findById(id);
        return new Response(booking, 200, "SUCCESS");
    }
}
