package com.ias.infrastructure.mapper;

import com.ias.domain.model.Booking;
import com.ias.domain.model.StatusBooking;
import com.ias.domain.model.Ticket;
import com.ias.infrastructure.driven_adapters.entity.BookingEntity;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.driven_adapters.entity.TicketEntity;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.entry_points.DTO.BookingDTO;
import com.ias.infrastructure.entry_points.DTO.FlightDTO;
import com.ias.infrastructure.entry_points.DTO.TicketDTO;
import com.ias.infrastructure.entry_points.DTO.UserDTO;

public class BookingMapper {
    public static BookingEntity toEntity(Booking booking){
        return new BookingEntity(
                null,
                booking.getStatusBooking().toString(),
                booking.getTicket().getId()
        );
    }

    public static Booking fromEntitytoDomain(BookingEntity bookingEntity, TicketEntity ticketEntity, FlightEntity flightEntity, UserEntity userEntity){
        Ticket ticket = TicketMapper.fromEntityToDomain(ticketEntity, flightEntity, userEntity);
        return new Booking(
                bookingEntity.getId(),
                StatusBooking.valueOf(bookingEntity.getStatusBooking()),
                ticket
        );
    }

    public static Booking fromDTOtoDomain(BookingDTO bookingDTO, TicketDTO ticketDTO, FlightDTO flightDTO, UserDTO userDTO){
        Ticket ticket = TicketMapper.fromDTOtoDomain(ticketDTO, flightDTO, userDTO);
        return new Booking(
                bookingDTO.getId(),
                bookingDTO.getStatusBooking(),
                ticket
        );
    }

    public static Booking toDomain(BookingDTO bookingDTO, Ticket ticket){
        return new Booking(
                bookingDTO.getId(),
                bookingDTO.getStatusBooking(),
                ticket
        );
    }
}
