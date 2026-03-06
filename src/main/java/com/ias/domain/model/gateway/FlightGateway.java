package com.ias.domain.model.gateway;

import com.ias.domain.model.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightGateway {
    List<Flight> findAll();
    Flight findById(Integer id);
}
