package com.ias.domain.usecase;

import com.ias.domain.model.Flight;
import com.ias.domain.model.gateway.FlightGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FlightUseCaseTest {
    @Mock
    private FlightGateway flightGateway;

    @InjectMocks
    private FlightUseCase flightUseCase;

    @Test
    void findAll_shouldReturnFlights() {
        List<Flight> flightList = List.of(
                new Flight(1, "Bogota", "Cartagena", LocalDateTime.now(), LocalDateTime.now())
        );
        when(flightGateway.findAll()).thenReturn(flightList);

        List<Flight> result = flightUseCase.findAll();
        assertEquals(1, result.size());
        verify(flightGateway, times(1)).findAll();
    }

    @Test
    void findById_shouldReturnFlightById(){
        Flight flight = new Flight(1, "Cali", "Bogota", LocalDateTime.now(), LocalDateTime.now());
        when(flightGateway.findById(1)).thenReturn(flight);

        Flight result = flightUseCase.findById(1);
        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(flightGateway, times(1)).findById(1);
    }
}
