package org.serg.spring.jwtauth.service;

import lombok.RequiredArgsConstructor;
import org.serg.spring.jwtauth.dto.LoginRequest;
import org.serg.spring.jwtauth.dto.LoginResponse;
import org.serg.spring.jwtauth.dto.UserRegisterRequest;
import org.serg.spring.jwtauth.entity.User;
import org.serg.spring.jwtauth.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    @Override
    public void registerUser(UserRegisterRequest registerRequest) {

        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new RuntimeException("Такой юзер существует");
        }

        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .build();

        userRepository.save(user);

    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User не найден"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Ошибочный пароль");
        }

        String token = jwtService.generateToken(user.getUsername());
        return new LoginResponse(token);
    }
}
