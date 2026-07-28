package com.example.demo.Service;

import org.springframework.security.authentication.
        AuthenticationManager;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.
        PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.*;
import com.example.demo.Entity.User;
import com.example.demo.Repo.UserRepository;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AuthenticationManager manager;

    public AuthService(
            UserRepository repo,
            PasswordEncoder encoder,
            JwtService jwtService,
            AuthenticationManager manager) {

        this.repo = repo;
        this.encoder = encoder;
        this.jwtService = jwtService;
        this.manager = manager;
    }

    public String register(RegisterRequest req) {

        User user = new User();

        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(
                encoder.encode(req.getPassword())
        );
        user.setRole(req.getRole());

        repo.save(user);

        return "User Registered";
    }

    public String login(LoginRequest req) {

        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getEmail(),
                        req.getPassword()
                )
        );

        return jwtService.generateToken(
                req.getEmail()
        );
    }
}