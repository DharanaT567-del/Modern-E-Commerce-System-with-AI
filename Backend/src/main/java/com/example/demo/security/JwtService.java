package com.example.demo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

import java.util.Date;

@Service
public class JwtService {

    private final SecretKey secretKey;

    private final long expiration;

    public JwtService(

            @Value("${jwt.secret}")
            String secret,

            @Value("${jwt.expiration}")
            long expiration) {

        byte[] keyBytes = Decoders.BASE64.decode(secret);

        this.secretKey =
                Keys.hmacShaKeyFor(keyBytes);

        this.expiration = expiration;
    }

    // Generate JWT token
    public String generateToken(String username) {

        Date currentDate = new Date();

        Date expiryDate = new Date(
                currentDate.getTime() + expiration
        );

        return Jwts.builder()

                .subject(username)

                .issuedAt(currentDate)

                .expiration(expiryDate)

                .signWith(secretKey, Jwts.SIG.HS256)

                .compact();
    }

    // Validate token and extract claims
    public Claims extractClaims(String token) {

        return Jwts.parser()

                .verifyWith(secretKey)

                .build()

                .parseSignedClaims(token)

                .getPayload();
    }

    // Extract username
    public String extractUsername(String token) {

        return extractClaims(token).getSubject();
    }
}