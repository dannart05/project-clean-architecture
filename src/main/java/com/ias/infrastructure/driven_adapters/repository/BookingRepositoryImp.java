package com.ias.infrastructure.driven_adapters.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ias.domain.model.*;
import com.ias.domain.model.gateway.BookingGateway;
import com.ias.infrastructure.driven_adapters.entity.BookingEntity;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.driven_adapters.entity.TicketEntity;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.entry_points.DTO.TicketDTO;
import com.ias.infrastructure.exception.NotFoundException;
import com.ias.infrastructure.mapper.BookingMapper;
import com.ias.infrastructure.mapper.FligthMapper;
import com.ias.infrastructure.mapper.TicketMapper;
import com.ias.infrastructure.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class BookingRepositoryImp implements BookingGateway {
    ObjectMapper mapper = new ObjectMapper();
    private static final Logger log = LoggerFactory.getLogger(BookingRepositoryImp.class);

    private final IBookingRepository bookingRepository;
    private final ITicketRepository ticketRepository;
    private final IFlightRepository flightRepository;
    private final IUserRepository userRepository;

    public BookingRepositoryImp(IBookingRepository bookingRepository, ITicketRepository ticketRepository, IFlightRepository flightRepository, IUserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Booking save(Booking booking) {
        TicketEntity ticketEntity = ticketRepository.findById(booking.getTicket().getId()).orElseThrow(() -> new
                NotFoundException("Ticket no encontrado"));

        FlightEntity flightEntity = flightRepository.findById(ticketEntity.getFlightId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        UserEntity userEntity = userRepository.findById(ticketEntity.getUserId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));

        Ticket ticket = TicketMapper.fromEntityToDomain(ticketEntity, flightEntity, userEntity);
        booking.setTicket(ticket);
        booking.setStatusBooking(StatusBooking.ON_TIME);
        BookingEntity bookingEntity = bookingRepository.save(BookingMapper.toEntity(booking));

        Booking bookingSaved = BookingMapper.fromEntitytoDomain(bookingEntity, ticketEntity, flightEntity, userEntity);
        try {
            log.info("Reservacion guardada: {}", mapper.writeValueAsString(bookingSaved));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return bookingSaved;
    }

    @Override
    public Booking cancel(Integer id) {
        BookingEntity bookingEntity = bookingRepository.findById(id).orElseThrow(() -> new
                NotFoundException("Reserva no encontrada"));
        bookingEntity.setStatusBooking(StatusBooking.CANCELLED.toString());
        BookingEntity bookingSaved = bookingRepository.save(bookingEntity);

        TicketEntity ticketEntity = ticketRepository.findById(bookingEntity.getTicketId()).orElseThrow(() -> new
                NotFoundException("Ticket no encontrado"));

        FlightEntity flightEntity = flightRepository.findById(ticketEntity.getFlightId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        UserEntity userEntity = userRepository.findById(ticketEntity.getUserId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));

        Booking bookingCanceled = BookingMapper.fromEntitytoDomain(bookingSaved, ticketEntity, flightEntity, userEntity);
        bookingCanceled.setStatusBooking(StatusBooking.CANCELLED);
        try {
            log.info("Reservacion cancelada: {}", mapper.writeValueAsString(bookingCanceled));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return bookingCanceled;
    }

    @Override
    public Booking findById(Integer id) {
        BookingEntity bookingEntity = bookingRepository.findById(id).orElseThrow(() -> new
                NotFoundException("Reserva no encontrada"));
        TicketEntity ticketEntity = ticketRepository.findById(bookingEntity.getTicketId()).orElseThrow(() -> new
                NotFoundException("Ticket no encontrado"));

        FlightEntity flightEntity = flightRepository.findById(ticketEntity.getFlightId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        UserEntity userEntity = userRepository.findById(ticketEntity.getUserId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));

        Booking bookingFound = BookingMapper.fromEntitytoDomain(bookingEntity, ticketEntity, flightEntity, userEntity);
        try {
            log.info("Reservacion encontrada: {}", mapper.writeValueAsString(bookingFound));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return bookingFound;
    }

    @Override
    public Booking update(Booking booking) {
        BookingEntity bookingEntity = bookingRepository.findById(booking.getId()).orElseThrow(() -> new
                NotFoundException("Reserva no encontrada"));

        TicketEntity ticketEntity = ticketRepository.findById(bookingEntity.getTicketId()).orElseThrow(() -> new
                NotFoundException("Ticket no encontrado"));

        FlightEntity flightEntity = flightRepository.findById(ticketEntity.getFlightId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        flightEntity.setDepartureDate(booking.getTicket().getFlight().getDepartureDate());
        flightEntity.setArrivalDate(booking.getTicket().getFlight().getArrivalDate());
        flightRepository.save(flightEntity);

        UserEntity userEntity = userRepository.findById(ticketEntity.getUserId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));


        Booking bookingUpdate = BookingMapper.fromEntitytoDomain(bookingRepository.save(bookingEntity), ticketEntity, flightEntity, userEntity
        );
        try {
            log.info("Reservacion actualizada: {}", mapper.writeValueAsString(bookingUpdate));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return bookingUpdate;
    }
}
