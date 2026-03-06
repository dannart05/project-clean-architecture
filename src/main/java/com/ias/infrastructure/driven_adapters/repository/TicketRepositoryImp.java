package com.ias.infrastructure.driven_adapters.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ias.domain.model.Flight;
import com.ias.domain.model.Ticket;
import com.ias.domain.model.User;
import com.ias.domain.model.gateway.TicketGateway;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.driven_adapters.entity.TicketEntity;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.exception.NotFoundException;
import com.ias.infrastructure.mapper.FligthMapper;
import com.ias.infrastructure.mapper.TicketMapper;
import com.ias.infrastructure.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class TicketRepositoryImp implements TicketGateway {
    ObjectMapper mapper = new ObjectMapper();
    private static final Logger log = LoggerFactory.getLogger(TicketRepositoryImp.class);
    private final ITicketRepository ticketRepository;
    private final IFlightRepository flightRepository;
    private final IUserRepository userRepository;

    public TicketRepositoryImp(ITicketRepository ticketRepository, IFlightRepository flightRepository, IUserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Ticket save(Ticket ticket) {
        FlightEntity flightEntity = flightRepository.findById(ticket.getFlight().getId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        UserEntity userEntity = userRepository.findById(ticket.getUser().getId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));

        Flight flight = FligthMapper.fromEntityToDomain(flightEntity);
        User user = UserMapper.fromEntityToDomain(userEntity);
        ticket.setFlight(flight);
        ticket.setUser(user);

        TicketEntity ticketEntity = ticketRepository.save(TicketMapper.toEntity(ticket, ticket.getFlight(), ticket.getUser()));

        Ticket ticketSaved = TicketMapper.fromEntityToDomain(ticketEntity, flightEntity, userEntity);
        try {
            log.info("Ticket guardado: {}", mapper.writeValueAsString(ticketSaved));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return ticketSaved;
    }

    @Override
    public Ticket findById(Integer id) {
        TicketEntity ticketEntity = ticketRepository.findById(id).orElseThrow(() -> new
                NotFoundException("Ticket no encontrado"));
        FlightEntity flightEntity = flightRepository.findById(ticketEntity.getFlightId()).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));
        UserEntity userEntity = userRepository.findById(ticketEntity.getUserId()).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));

        Ticket ticketFound = TicketMapper.fromEntityToDomain(ticketEntity, flightEntity, userEntity);
        try {
            log.info("Ticket encontrado: {}", mapper.writeValueAsString(ticketFound));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return ticketFound;
    }
}
