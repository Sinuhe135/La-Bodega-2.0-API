package com.velazduran.labodegapi.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.velazduran.labodegapi.entities.User;

public interface UserRepository extends JpaRepository<User, UUID>{
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.auth")
    List<User> findAllWithAuth(Sort sort);
}
