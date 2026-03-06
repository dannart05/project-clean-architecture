package com.ias.infrastructure.driven_adapters.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ias.domain.model.User;
import com.ias.domain.model.gateway.UserGateway;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.exception.NotFoundException;
import com.ias.infrastructure.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImp implements UserGateway {
    private static final Logger log = LoggerFactory.getLogger(UserRepositoryImp.class);
    private final IUserRepository userRepository;

    public UserRepositoryImp(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User findById(Integer id) {
        ObjectMapper mapper = new ObjectMapper();
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new
                NotFoundException("Usuario no encontrado"));
        User userFound = UserMapper.fromEntityToDomain(user);
        try {
            log.info("Usuario encontrado: {}", mapper.writeValueAsString(userFound));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return userFound;
    }
}
