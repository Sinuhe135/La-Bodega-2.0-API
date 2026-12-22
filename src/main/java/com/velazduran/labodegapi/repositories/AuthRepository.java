package com.velazduran.labodegapi.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velazduran.labodegapi.entities.Auth;

public interface AuthRepository extends JpaRepository<Auth, UUID> {

}
