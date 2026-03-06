package com.ias.domain.model.gateway;


import com.ias.domain.model.User;

public interface UserGateway {
    User findById(Integer id);
}
