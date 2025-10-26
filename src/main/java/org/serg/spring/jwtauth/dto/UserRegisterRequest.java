package org.serg.spring.jwtauth.dto;

import lombok.Data;

@Data
public class UserRegisterRequest {
    private String username;
    private String password;
}
