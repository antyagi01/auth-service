package com.security.authservice.service;

import com.security.authservice.dto.MessageResponseDTO;
import com.security.authservice.dto.RegisterRequestDTO;

public interface AuthService {
    MessageResponseDTO register(RegisterRequestDTO request);
}
