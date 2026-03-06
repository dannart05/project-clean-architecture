package com.ias.infrastructure.mapper;

import com.ias.domain.model.Flight;
import com.ias.infrastructure.driven_adapters.entity.FlightEntity;
import com.ias.infrastructure.entry_points.DTO.FlightDTO;

public class FligthMapper {
    public static Flight fromEntityToDomain(FlightEntity flightEntity){
        return new Flight(
                flightEntity.getId(),
                flightEntity.getOrigin(),
                flightEntity.getDestination(),
                flightEntity.getDepartureDate(),
                flightEntity.getArrivalDate()
        );
    }

    public static Flight fromDTOtoDomain(FlightDTO flightDTO){
        return new Flight(
                flightDTO.getId(),
                flightDTO.getOrigin(),
                flightDTO.getDestination(),
                flightDTO.getDepartureDate(),
                flightDTO.getArrivalDate()
        );
    }
}
