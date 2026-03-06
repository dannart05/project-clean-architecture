package com.ias.infrastructure.driven_adapters.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ias.domain.model.Flight;
import com.ias.domain.model.gateway.FlightGateway;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.exception.NotFoundException;
import com.ias.infrastructure.mapper.FligthMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.StreamSupport;

@Repository
public class FlightRepositoryImp implements FlightGateway {
    ObjectMapper mapper = new ObjectMapper();
    private static final Logger log = LoggerFactory.getLogger(FlightRepositoryImp.class);
    private final IFlightRepository flightRepository;

    public FlightRepositoryImp(IFlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public List<Flight> findAll() {
        List<Flight> flightsFound = StreamSupport.stream(flightRepository.findAll().spliterator(), false)
                .map(FligthMapper::fromEntityToDomain)
                .toList();

        try {
            log.info("Vuelos encontrados: {}", mapper.writeValueAsString(flightsFound));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return flightsFound;
    }

    @Override
    public Flight findById(Integer id) {
        FlightEntity flightEntity = flightRepository.findById(id).orElseThrow(() -> new
                NotFoundException("Vuelo no encontrado"));

        Flight flightFound = FligthMapper.fromEntityToDomain(flightEntity);
        try {
            log.info("Vuelo encontrado: {}", mapper.writeValueAsString(flightFound));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return flightFound;
    }
}
