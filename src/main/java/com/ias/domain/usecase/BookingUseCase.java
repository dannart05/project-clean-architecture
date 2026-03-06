package com.ias.domain.usecase;

import com.ias.domain.model.Booking;
import com.ias.domain.model.gateway.BookingGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BookingUseCase {
    private static final Logger log = LoggerFactory.getLogger(BookingUseCase.class);

    private final BookingGateway bookingGateway;

    public BookingUseCase(BookingGateway bookingGateway) {
        this.bookingGateway = bookingGateway;
    }

    public Booking save(Booking booking) {
        log.info("Guardando reservación: {}", booking);
        return bookingGateway.save(booking);
    }
    public Booking findById(Integer id) {
        log.info("Buscando reservación por id: {}", id);
        return bookingGateway.findById(id);
    }
    public Booking update(Booking booking) {
        log.info("Actualizando reservación: {}", booking);
        return  bookingGateway.update(booking);
    }

    public Booking cancel(Integer id) {
        log.info("Cambiando estado de reservación: {}", id);
        return bookingGateway.cancel(id);
    }
}
