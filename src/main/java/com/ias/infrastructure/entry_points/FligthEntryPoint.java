package com.ias.infrastructure.entry_points;

import com.ias.domain.model.Flight;
import com.ias.domain.usecase.FlightUseCase;
import com.ias.infrastructure.entry_points.DTO.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/airline/flights")
public class FligthEntryPoint {
    private final FlightUseCase flightUseCase;

    public FligthEntryPoint(FlightUseCase flightUseCase) {
        this.flightUseCase = flightUseCase;
    }

    @GetMapping
    public Response findAll(){
        List<Flight> flightList = flightUseCase.findAll();
        return new Response(flightList, 200, "SUCCESS");
    }

    @GetMapping("/{id}")
    public Response findById(@PathVariable Integer id){
        Flight flight = flightUseCase.findById(id);
        return new Response(flight, 200, "SUCCESS");
    }
}
