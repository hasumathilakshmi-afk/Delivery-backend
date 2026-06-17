package com.deliverytracking.controller;
import com.deliverytracking.security.JwtService;
import com.deliverytracking.dto.LoginRequest;
import com.deliverytracking.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.deliverytracking.enums.Role;
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token =
                jwtService.generateToken(
                        "admin",
                        Role.ADMIN
                );

        return new LoginResponse(token);
    }

}