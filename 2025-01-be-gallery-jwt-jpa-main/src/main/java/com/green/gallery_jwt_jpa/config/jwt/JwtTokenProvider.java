package com.green.gallery_jwt_jpa.config.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

public class JwtTokenProvider {
    @Slf4j
    @Component
    @RequiredArgsConstructor
    public class JwtTokenProvider {
        private final ObjectMapper objectMapper; // Jackson 라이브러리 (JSON to Object, Object to JSON)
    }
}
