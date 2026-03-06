package com.ias.infrastructure.driven_adapters.repository;

import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import org.springframework.data.repository.CrudRepository;

public interface IFlightRepository extends CrudRepository<FlightEntity, Integer> {
}
