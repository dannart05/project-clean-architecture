package com.ias.domain.usecase;

import com.ias.domain.model.Flight;
import com.ias.domain.model.gateway.FlightGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class FlightUseCase {
    private static final Logger log = LoggerFactory.getLogger(FlightUseCase.class);

    private final FlightGateway flightGateway;

    public FlightUseCase(FlightGateway flightGateway) {
        this.flightGateway = flightGateway;
    }

    public List<Flight> findAll() {
        log.info("Buscando vuelos disponibles");
        return flightGateway.findAll();
    }
    public Flight findById(Integer id) {
        log.info("Buscando vuelo con id: {}", id);
        return flightGateway.findById(id);
    }
}
