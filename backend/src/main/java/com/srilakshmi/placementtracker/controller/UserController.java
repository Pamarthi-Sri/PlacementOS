package com.srilakshmi.placementtracker.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.srilakshmi.placementtracker.dto.LoginRequest;
import com.srilakshmi.placementtracker.model.User;
import com.srilakshmi.placementtracker.service.UserService;

@CrossOrigin(origins = "*")
@RestController
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) throws Exception {

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginrequest) throws Exception {

        return service.login(
                loginrequest.getEmail(),
                loginrequest.getPassword()
        );
    }
}