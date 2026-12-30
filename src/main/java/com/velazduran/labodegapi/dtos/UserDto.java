package com.velazduran.labodegapi.dtos;

import java.time.Instant;
import java.util.UUID;

import com.velazduran.labodegapi.entities.User;

public class UserDto {
    private UUID id;
    private Instant lastLogin;
    private Instant creationDate;
    private String username;

    public UserDto(UUID id, Instant lastLogin, Instant creationDate, String username) {
        this.id = id;
        this.lastLogin = lastLogin;
        this.creationDate = creationDate;
        this.username = username;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Instant getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Instant lastLogin) {
        this.lastLogin = lastLogin;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Instant creationDate) {
        this.creationDate = creationDate;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public static UserDto fromUser(User user) { //change to dedicated mapper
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
