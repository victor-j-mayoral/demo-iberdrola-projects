package com.iberdrola.demo.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.iberdrola.demo.entity.User;
import com.iberdrola.demo.exception.ApiException;
import com.iberdrola.demo.exception.UserNotFoundException;
import com.iberdrola.demo.repository.UserRepository;


/**
 * Service class for User management operations.
 */
@Service
@Transactional
public class UserService {

	
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    
    /**
     * Gets all users.
     *
     * @return A list of all users
     */
    public List<User> findAll() {
        return repository.findAll();
    }

    
    /**
     * Gets a user by ID.
     *
     * @param id The user ID
     * @return The user
     * @throws UserNotFoundException if the user is not found
     */
    @Transactional(readOnly = true)
    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    
    /**
     * Creates a new user.
     *
     * @param user The user to create
     * @return The created user
     * @throws WebApplicationException if a user with the email already exists
     */
    public User create(User user) {
    	
        // Check if email already exists
        Optional<User> existingUser = repository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already in use");
        }

        // Hash the password
        if (user.getPasswordHash() != null) {
            user.setPasswordHash(hashPassword(user.getPasswordHash()));
        }
    	
        return repository.save(user);
    }
    
    
    /**
     * Updates a user.
     *
     * @param id The user ID
     * @param user The updated user information
     * @return The updated user
     * @throws UserNotFoundException if the user is not found
     * @throws WebApplicationException if updating to an email that's already in use
     */
    public User update(Long id, User data) {
    	
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        // Check if email already exists and belongs to another user
        Optional<User> existingUserWithEmail = repository.findByEmail(user.getEmail());
        if (existingUserWithEmail.isPresent() && !existingUserWithEmail.get().getUserId().equals(id)) {
            throw new ApiException(HttpStatus.CONFLICT, "Email already in use");
        }
        else
        	user.setEmail(data.getEmail());
        
        user.setName(data.getName());
        
        // Hash the password if it has changed
        if (data.getPasswordHash() != null && 
            !data.getPasswordHash().matches("^[a-fA-F0-9]{64}$")) { // Simple check if it's already a SHA-256 hash
            user.setPasswordHash(hashPassword(data.getPasswordHash()));
        }        
        
        user.setAddress(data.getAddress());
        user.setPhoneNumber(data.getPhoneNumber());
                
        return repository.save(user);
    }

    
    /**
     * Deletes a user.
     *
     * @param id The user ID
     * @throws UserNotFoundException if the user is not found
     */
    public void delete(Long id) {
    	
        User user = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        
        repository.delete(user);
    }    
    
    
    public Optional<User> findByKeycloakSubject(String keycloakSubject) {
        return repository.findByKeycloakSubject(keycloakSubject);
    }
    
    
    /**
     * Simple password hashing using SHA-256.
     * Note: In a production environment, use a more secure hashing algorithm with salt
     *
     * @param password The password to hash
     * @return The hashed password
     */
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Failed to hash password", e);
        }
    }
    
}
