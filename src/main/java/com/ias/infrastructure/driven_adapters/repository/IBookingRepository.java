package com.ias.infrastructure.driven_adapters.repository;

import com.ias.infrastructure.driven_adapters.entity.BookingEntity;
import org.springframework.data.repository.CrudRepository;

public interface IBookingRepository extends CrudRepository<BookingEntity, Integer> {
}
