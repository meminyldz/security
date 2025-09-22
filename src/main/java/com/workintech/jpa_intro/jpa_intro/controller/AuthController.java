package com.workintech.jpa_intro.jpa_intro.controller;

import com.workintech.jpa_intro.jpa_intro.dto.RegisterUser;
import com.workintech.jpa_intro.jpa_intro.entity.user.AppUser;
import com.workintech.jpa_intro.jpa_intro.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private AuthenticationService authenticationService;

    @Autowired
    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping
    public AppUser register (@RequestBody RegisterUser registerUser){
        return authenticationService.register(registerUser.getFullName(),registerUser.getEmail(), registerUser.getPassword());
    }
}
