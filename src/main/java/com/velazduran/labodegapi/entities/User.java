package com.velazduran.labodegapi.entities;

import java.time.Instant;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "app_users")
public class User {

    @Id
    @GeneratedValue
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;

    @CreationTimestamp
    @Column(name = "last_login", nullable = false)
    private Instant lastLogin;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false, updatable = false)
    private Instant creationDate;

    // @OneToOne(
    //     mappedBy = "user", 
    //     cascade = CascadeType.ALL, 
    //     orphanRemoval = true, 
    //     fetch = FetchType.LAZY
    // )
    // private Auth auth;
    // Commented for simplicity
    // Uncomment for parent to child lookup, and cascade operations in memory
    // We could save just a user with the auth property and both will save

    public User() {
    }

    public UUID getId() {
        return id;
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

    // public Auth getAuth() {
    //     return auth;
    // }

    // public void setAuth(Auth auth) {
    //     this.auth = auth;
    //     if (auth != null) auth.setUser(this);
    // }
}
