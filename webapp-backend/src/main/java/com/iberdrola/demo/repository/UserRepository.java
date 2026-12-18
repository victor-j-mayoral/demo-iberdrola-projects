package com.iberdrola.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iberdrola.demo.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    
	Optional<User> findByEmail(String email);
	
	Optional<User> findByKeycloakSubject(String keycloakSubject);
}
