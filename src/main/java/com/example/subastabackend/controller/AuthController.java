package com.example.subastabackend.controller;
import com.example.subastabackend.controller.dto.UserLogin;
import com.example.subastabackend.service.AuthService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(value = "*")
@RequestMapping("/api/v1.0/auth")
@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody UserLogin userLogin) {
        return authService.login(userLogin);
    }
}