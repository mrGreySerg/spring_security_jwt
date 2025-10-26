package org.serg.spring.jwtauth.service;

import org.serg.spring.jwtauth.dto.LoginRequest;
import org.serg.spring.jwtauth.dto.LoginResponse;
import org.serg.spring.jwtauth.dto.UserRegisterRequest;
import org.serg.spring.jwtauth.entity.User;

public interface UserService {

    void registerUser(UserRegisterRequest registerRequest);
    LoginResponse login(LoginRequest request);

}
