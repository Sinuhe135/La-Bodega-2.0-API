package com.velazduran.labodegapi.mappers;

import com.velazduran.labodegapi.dtos.UserDto;
import com.velazduran.labodegapi.entities.User;

public class UserMapper {
    public static UserDto toUserDto(User user) {
         if (user == null) {
            return null;
        }

        return new UserDto(
            user.getId(),
            user.getLastLogin(),
            user.getCreationDate(),
            user.getAuth() != null ? user.getAuth().getUsername() : null
        );
    }
}
