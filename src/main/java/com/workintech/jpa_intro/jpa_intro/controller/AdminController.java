package com.workintech.jpa_intro.jpa_intro.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String getAdminPage() {
        return "Hoşgeldiniz, Admin!";
    }

    @GetMapping("/user")
    public String getUserPage() {
        return "Hoşgeldiniz, User!";
    }
}
