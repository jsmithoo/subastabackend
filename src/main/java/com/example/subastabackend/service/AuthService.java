package com.example.subastabackend.service;

import com.example.subastabackend.controller.dto.UserLogin;
import com.example.subastabackend.exception.UnauthorizationException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JwtService jwtService;
    private final UserService userService;

    public AuthService(JwtService jwtService, UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    public String login(UserLogin userLogin){
        return userService.findByUserName(userLogin.getUserName())
                .map(user -> {
                    if (user.getPassword().equalsIgnoreCase(userLogin.getPassword())){
                        return jwtService.generateToken(user.getUserName());
                    }
                    throw new UnauthorizationException("No Autorizado");
                }).orElseThrow(() -> new UnauthorizationException("Intente con otro password"));
    }


}
