package com.ias.application;

import com.ias.domain.model.gateway.BookingGateway;
import com.ias.domain.model.gateway.FlightGateway;
import com.ias.domain.model.gateway.TicketGateway;
import com.ias.domain.model.gateway.UserGateway;
import com.ias.domain.usecase.BookingUseCase;
import com.ias.domain.usecase.FlightUseCase;
import com.ias.domain.usecase.TicketUseCase;
import com.ias.domain.usecase.UserUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public BookingUseCase bookingUseCase(BookingGateway bookingGateway){
        return new BookingUseCase(bookingGateway);
    }

    @Bean
    public FlightUseCase flightUseCase(FlightGateway flightGateway){
        return new FlightUseCase(flightGateway);
    }

    @Bean
    public TicketUseCase ticketUseCase(TicketGateway ticketGateway){
        return new TicketUseCase(ticketGateway);
    }

    @Bean
    public UserUseCase userUseCase(UserGateway userGateway){
        return new UserUseCase(userGateway);
    }
}
