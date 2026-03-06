package com.ias.infrastructure.mapper;


import com.ias.domain.model.User;
import com.ias.infrastructure.driven_adapters.entity.UserEntity;
import com.ias.infrastructure.entry_points.DTO.UserDTO;

public class UserMapper {
    public static UserEntity toEntity(User user){
        return new UserEntity(
                user.getId(),
                user.getName()
        );
    }

    public static User fromEntityToDomain(UserEntity userEntity){
        return new User(
                userEntity.getId(),
                userEntity.getName()
        );
    }

    public static User fromDTOtoDomain(UserDTO userDTO){
        return new User(
                userDTO.getId(),
                userDTO.getName()
        );
    }
}
