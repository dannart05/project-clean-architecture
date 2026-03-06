package com.ias.infrastructure.driven_adapters.entity;

import com.ias.domain.model.StatusBooking;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("BOOKINGS")
public class BookingEntity {
    @Id
    private Integer id;
    private String statusBooking;
    private Integer ticketId;

    public BookingEntity() {
    }

    public BookingEntity(Integer id, String statusBooking, Integer ticketId) {
        this.id = id;
        this.statusBooking = statusBooking;
        this.ticketId = ticketId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatusBooking() {
        return statusBooking;
    }

    public void setStatusBooking(String statusBooking) {
        this.statusBooking = statusBooking;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }
}
