package com.ias.domain.usecase;

import com.ias.domain.model.User;
import com.ias.domain.model.gateway.UserGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserUseCase {
    private static final Logger log = LoggerFactory.getLogger(UserUseCase.class);
    private final UserGateway userGateway;

    public UserUseCase(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public User findById(Integer id) {
        log.info("Obteniendo usuario con id: {}", id);
        return userGateway.findById(id);
    }
}
