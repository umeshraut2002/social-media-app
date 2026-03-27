package com.socialmedia.app.config;

import com.socialmedia.app.entity.Role;
import com.socialmedia.app.entity.User;
import com.socialmedia.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner seedDemoUser(
            @Value("${app.demo-user.enabled:true}") boolean enabled,
            @Value("${app.demo-user.username:demo_user}") String username,
            @Value("${app.demo-user.email:demo@example.com}") String email,
            @Value("${app.demo-user.password:password123}") String password,
            @Value("${app.demo-user.full-name:Demo User}") String fullName,
            @Value("${app.demo-user.bio:Starter account for quick login and UI testing.}") String bio,
            @Value("${app.demo-user.profile-picture-url:}") String profilePictureUrl
    ) {
        return args -> {
            if (!enabled) {
                return;
            }

            if (userRepository.existsByEmail(email) || userRepository.existsByUsername(username)) {
                return;
            }

            userRepository.save(User.builder()
                    .username(username)
                    .email(email)
                    .password(passwordEncoder.encode(password))
                    .fullName(fullName)
                    .bio(bio)
                    .profilePictureUrl(profilePictureUrl)
                    .role(Role.USER)
                    .build());
        };
    }
}
