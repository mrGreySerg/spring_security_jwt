package org.serg.spring.jwtauth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/test/hello")
public class TestController {

    @GetMapping
    public String printHello() {
        return "Привет авторизированный пользователь";
    }

}
