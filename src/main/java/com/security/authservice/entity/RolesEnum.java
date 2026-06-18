package com.security.authservice.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum RolesEnum {
    ROLE_USER("USER"),
    ROLE_ADMIN("ADMIN");

    @JsonValue
    private final String value;

    @JsonCreator
    public static RolesEnum fromValue(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return null;
        }

        return Arrays.stream(values())
                .filter(role -> role.value.equalsIgnoreCase(rawValue)
                        || role.name().equalsIgnoreCase(rawValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown role: " + rawValue));
    }
}

