package com.example.demo.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {


    private final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey123456789";


    private SecretKey getSigningKey() {

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes()
        );

    }



    public String generateToken(String username) {


        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60 * 10
                        )
                )

                .signWith(
                        getSigningKey(),
                        SignatureAlgorithm.HS256
                )

                .compact();

    }




    public String extractUsername(String token) {


        Claims claims =
                Jwts.parserBuilder()

                        .setSigningKey(getSigningKey())

                        .build()

                        .parseClaimsJws(token)

                        .getBody();


        return claims.getSubject();

    }




    public boolean validateToken(
            String token,
            UserDetails userDetails
    ) {


        String username = extractUsername(token);


        return username.equals(
                userDetails.getUsername()
        )
                &&
                !isExpired(token);

    }




    private boolean isExpired(String token) {


        Claims claims =
                Jwts.parserBuilder()

                        .setSigningKey(getSigningKey())

                        .build()

                        .parseClaimsJws(token)

                        .getBody();


        return claims.getExpiration()
                .before(new Date());

    }

}