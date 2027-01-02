package com.velazduran.labodegapi.dtos;

import java.time.Instant;
import java.util.UUID;

// import com.fasterxml.jackson.annotation.JsonIgnore;

public class UserDto {
    // @JsonIgnore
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
}
