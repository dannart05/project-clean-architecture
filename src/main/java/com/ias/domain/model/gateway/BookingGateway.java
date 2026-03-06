package com.ias.domain.model.gateway;

import com.ias.domain.model.Booking;

import java.util.Optional;

public interface BookingGateway {
    Booking save(Booking booking);
    Booking findById(Integer id);
    Booking update(Booking booking);
    Booking cancel(Integer id);

}
