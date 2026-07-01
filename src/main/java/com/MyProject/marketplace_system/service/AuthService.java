package com.MyProject.marketplace_system.service;

//package com.example.marketplace.service;

import com.MyProject.marketplace_system.dto.*;
import com.MyProject.marketplace_system.entity.User;
import com.MyProject.marketplace_system.repository.UserRepository;
import com.MyProject.marketplace_system.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder encoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    public String register(RegisterRequest request) {

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "User registered successfully";
    }

    // LOGIN
    public String login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return "Invalid credentials (user not found)";
        }

        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            return "Invalid credentials (wrong password)";
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
