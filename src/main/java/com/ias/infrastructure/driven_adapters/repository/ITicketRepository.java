package com.ias.infrastructure.driven_adapters.repository;

import com.ias.infrastructure.driven_adapters.entity.TicketEntity;
import org.springframework.data.repository.CrudRepository;

public interface ITicketRepository extends CrudRepository<TicketEntity, Integer> {
}
