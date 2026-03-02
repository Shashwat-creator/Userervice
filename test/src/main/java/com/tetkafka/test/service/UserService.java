package com.tetkafka.test.service;



import com.tetkafka.test.dto.RegisterRequest;
import com.tetkafka.test.entity.User;
import com.tetkafka.test.repository.UserRepository;

import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final JWTService jwtService;
    private final PasswordEncoder passwordEncoder;
    public String register(RegisterRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .build();

        userRepository.save(user);
       // userRepository.save(user);
        return jwtService.generateToken(user.getUsername(),user.getRole());
    }

    public String login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (passwordEncoder.matches(password, user.getPassword())) {
            return jwtService.generateToken(username,user.getRole());
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}
