
package com.naveens.finora.auth.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();

        // Test-only 256-bit key, Base64 encoded
        String testSecret =
                "MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=";

        ReflectionTestUtils.setField(
                jwtService,
                "secret",
                testSecret
        );
    }

    @Test
    void shouldGenerateAndExtractUserId() {

        String token = jwtService.generateToken(
                10L,
                "test@example.com"
        );

        Long userId = jwtService.extractUserId(token);

        assertEquals(10L, userId);
    }

    @Test
    void shouldRejectInvalidToken() {

        assertThrows(
                Exception.class,
                () -> jwtService.extractUserId("invalid-token")
        );
    }

    @Test
    void shouldRejectExpiredToken() {

        byte[] keyBytes = Base64.getDecoder().decode("MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=");


        String expiredToken = Jwts.builder()
                .subject("10")
                .issuedAt(new Date(System.currentTimeMillis() - 7200000))
                .expiration(new Date(System.currentTimeMillis() - 3600000))
                .signWith(Keys.hmacShaKeyFor(keyBytes))
                .compact();

        assertThrows( JwtException.class, () -> jwtService.extractUserId(expiredToken)
        );

    }

    @Test
    void shouldRejectTokenWithWrongSignature() {
        SecretKey wrongKey = Keys.hmacShaKeyFor( "abcdefghijklmnopqrstuvwxyz123456".getBytes() );

        String token = Jwts.builder()
                .subject("10")
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600000))
                .signWith(wrongKey)
                .compact();

        assertThrows(JwtException.class, ()-> jwtService.extractUserId(token));
    }
    }
