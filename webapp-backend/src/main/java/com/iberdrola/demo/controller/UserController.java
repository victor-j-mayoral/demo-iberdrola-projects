package com.iberdrola.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.iberdrola.demo.entity.User;
import com.iberdrola.demo.service.UserService;

import org.springframework.security.oauth2.jwt.Jwt;
import jakarta.validation.Valid;


/**
 * REST resource for user management operations.
 * Provides endpoints for creating, retrieving, updating, and deleting users.
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    private final UserService userService;
        
    public UserController(UserService userService) {
        this.userService = userService;
    }

    
    @GetMapping
    public List<User> getAllUsers() {
         return userService.findAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id,
            @AuthenticationPrincipal Jwt jwt) {

    	// Token contains the authenticated user id
        String username = jwt.getClaimAsString("preferred_username");

        // This avoids that an user could see another's one profile
        if (!String.valueOf(id).equals(username)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No puedes consultar este usuario"
            );
        }    	
    	
        return userService.findById(id);
    }

    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
    	return userService.create(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,             
    						@Valid @RequestBody User user) {
        return userService.update(id, user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
    	userService.delete(id);
    }
    
}
