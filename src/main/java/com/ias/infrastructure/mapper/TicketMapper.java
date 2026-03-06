package com.ias.infrastructure.mapper;

import com.ias.domain.model.Booking;
import com.ias.domain.model.Flight;
import com.ias.domain.model.Ticket;
import com.ias.domain.model.User;
import com.ias.infrastructure.driven_adapters.entity.BookingEntity;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.driven_adapters.entity.TicketEntity;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.entry_points.DTO.FlightDTO;
import com.ias.infrastructure.entry_points.DTO.TicketDTO;
import com.ias.infrastructure.entry_points.DTO.UserDTO;

public class TicketMapper {
    public static TicketEntity toEntity(Ticket ticket, Flight flight, User user){
        return new TicketEntity(
                ticket.getId(),
                ticket.getSeatNumber(),
                ticket.getDescription(),
                flight.getId(),
                user.getId()
        );
    }

    public static Ticket fromEntityToDomain(TicketEntity ticketEntity, FlightEntity flightEntity, UserEntity userEntity){
        Flight flight = FligthMapper.fromEntityToDomain(flightEntity);
        User user = UserMapper.fromEntityToDomain(userEntity);
        return new Ticket(
                ticketEntity.getId(),
                ticketEntity.getSeatNumber(),
                ticketEntity.getDescription(),
                flight,
                user
        );
    }

    public static Ticket fromDTOtoDomain(TicketDTO ticketDTO, FlightDTO flightDTO, UserDTO userDTO){
        Flight flight = FligthMapper.fromDTOtoDomain(flightDTO);
        User user = UserMapper.fromDTOtoDomain(userDTO);
        return new Ticket(
                ticketDTO.getId(),
                ticketDTO.getSeatNumber(),
                ticketDTO.getDescription(),
                flight,
                user
        );
    }
}
