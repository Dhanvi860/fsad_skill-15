package com.jwt.backend5.controller;

import com.jwt.backend5.entity.User;
import com.jwt.backend5.repository.UserRepository;
import com.jwt.backend5.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.
        PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setPassword(
                encoder.encode(user.getPassword())
        );
        return repo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = repo.findByUsername(
                user.getUsername()
        ).orElse(null);

        if (dbUser != null &&
                encoder.matches(
                        user.getPassword(),
                        dbUser.getPassword()
                )) {

            return jwtService.generateToken(
                    dbUser.getUsername()
            );
        }

        throw new RuntimeException("Invalid Credentials");
    }

    @GetMapping("/admin/add")
    public String addEmployee() {
        return "ADMIN Added Employee";
    }

    @DeleteMapping("/admin/delete")
    public String deleteEmployee() {
        return "ADMIN Deleted Employee";
    }

    @GetMapping("/employee/profile")
    public String employeeProfile() {
        return "EMPLOYEE Profile Accessed";
    }
}