package com.srilakshmi.placementtracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.srilakshmi.placementtracker.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Find user by email
    Optional<User> findByEmail(String email);

    // Search user by email containing text
    List<User> findByEmailContaining(String query);

    // Search user by email starting with text
    List<User> findByEmailStartingWith(String query);

    // Search user by email ending with text
    List<User> findByEmailEndingWith(String query);

    // Search user by username
    List<User> findByUsernameContainingIgnoreCase(String query);

}
