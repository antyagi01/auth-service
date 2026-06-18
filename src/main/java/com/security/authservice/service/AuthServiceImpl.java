package com.security.authservice.service;

import com.security.authservice.dto.MessageResponseDTO;
import com.security.authservice.dto.RegisterRequestDTO;
import com.security.authservice.entity.RolesEnum;
import com.security.authservice.entity.User;
import com.security.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public MessageResponseDTO register(RegisterRequestDTO request) {
        RolesEnum role = Optional.ofNullable(request.getRole()).orElse(RolesEnum.ROLE_USER);

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        return new MessageResponseDTO("User registered successfully");
    }

}
