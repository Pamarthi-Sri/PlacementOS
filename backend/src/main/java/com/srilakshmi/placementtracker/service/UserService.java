package com.srilakshmi.placementtracker.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.srilakshmi.placementtracker.model.User;
import com.srilakshmi.placementtracker.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(User user) throws Exception {

        Optional<User> foundUser = repository.findByEmail(user.getEmail());

        if (foundUser.isPresent()) {
            throw new Exception("User already exists with this email");
        }

        return repository.save(user);
    }

    public String login(String email, String password) throws Exception {

        Optional<User> foundUser = repository.findByEmail(email);

        if (!foundUser.isPresent()) {
            throw new Exception("User not found");
        }

        User user = foundUser.get();

        if (!user.getPassword().equals(password)) {
            throw new Exception("Invalid Password");
        }

        return "Login Successful";
    }
}