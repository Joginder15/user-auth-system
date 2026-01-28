package com.jk.user_authentication_system.service;

import com.jk.user_authentication_system.dto.LoginRequest;
import com.jk.user_authentication_system.dto.LoginResponse;
import com.jk.user_authentication_system.dto.RegisterRequest;
import com.jk.user_authentication_system.entity.User;
import com.jk.user_authentication_system.repository.UserRepository;
import com.jk.user_authentication_system.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;


    public String register(RegisterRequest req) {

        if (userRepository.existsByEmail(req.getEmail())){
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        userRepository.save(user);
        return "User registered successfully";
    }


    public LoginResponse login(LoginRequest req) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));

        User user = userRepository.findByEmail(req.getEmail()).orElseThrow(() ->
                new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponse(token,
                user.getEmail(),
                user.getName());
    }

}
