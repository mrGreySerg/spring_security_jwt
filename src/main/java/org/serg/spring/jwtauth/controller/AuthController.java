package org.serg.spring.jwtauth.controller;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.serg.spring.jwtauth.dto.LoginRequest;
import org.serg.spring.jwtauth.dto.LoginResponse;
import org.serg.spring.jwtauth.dto.UserRegisterRequest;
import org.serg.spring.jwtauth.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    @Transactional
    public ResponseEntity<String> userRegister(@RequestBody UserRegisterRequest registerRequest) {
       userService.registerUser(registerRequest);
       return ResponseEntity.ok("User успешно зарегистрирован");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

}
