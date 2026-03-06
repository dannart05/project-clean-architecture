package com.ias.infrastructure.driven_adapters.repository;

import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

public interface IUserRepository extends CrudRepository<UserEntity, Integer> {
}
