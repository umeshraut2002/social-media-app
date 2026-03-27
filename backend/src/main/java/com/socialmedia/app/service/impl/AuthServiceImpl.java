package com.socialmedia.app.service.impl;

import com.socialmedia.app.dto.auth.AuthResponse;
import com.socialmedia.app.dto.auth.LoginRequest;
import com.socialmedia.app.dto.auth.RegisterRequest;
import com.socialmedia.app.entity.Role;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.exception.BadRequestException;
import com.socialmedia.app.exception.UnauthorizedException;
import com.socialmedia.app.repository.UserRepository;
import com.socialmedia.app.security.CustomUserDetails;
import com.socialmedia.app.security.JwtService;
import com.socialmedia.app.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username is already taken");
        }

        User user = userRepository.save(User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .bio("")
                .profilePictureUrl("")
                .role(Role.USER)
                .build());

        CustomUserDetails userDetails = new CustomUserDetails(user);
        String token = jwtService.generateToken(userDetails, Map.of("role", user.getRole().name(), "userId", user.getId()));
        return AuthResponse.builder()
                .token(token)
                .user(userMapper.toProfile(user, user))
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (Exception ex) {
            throw new UnauthorizedException("Invalid email or password");
        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));
        CustomUserDetails userDetails = new CustomUserDetails(user);
        String token = jwtService.generateToken(userDetails, Map.of("role", user.getRole().name(), "userId", user.getId()));

        return AuthResponse.builder()
                .token(token)
                .user(userMapper.toProfile(user, user))
                .build();
    }
}
