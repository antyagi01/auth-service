package com.security.authservice.controller;


import com.security.authservice.dto.MessageResponseDTO;
import com.security.authservice.dto.RegisterRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/auth")
public interface AuthController {
    ResponseEntity<MessageResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request);
}

