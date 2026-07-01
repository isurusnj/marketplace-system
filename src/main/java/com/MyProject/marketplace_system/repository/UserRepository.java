package com.MyProject.marketplace_system.repository;


//package com.example.marketplace.repository;

import com.MyProject.marketplace_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}