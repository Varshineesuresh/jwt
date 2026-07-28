package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.*;
import com.example.demo.Service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest req) {

        return service.register(req);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest req) {

        return service.login(req);
    }
}
