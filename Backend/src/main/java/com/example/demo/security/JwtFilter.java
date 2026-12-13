package com.example.demo.security;

import io.jsonwebtoken.JwtException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication
        .UsernamePasswordAuthenticationToken;

import org.springframework.security.core.context
        .SecurityContextHolder;

import org.springframework.security.core.userdetails
        .UserDetails;

import org.springframework.security.core.userdetails
        .UsernameNotFoundException;

import org.springframework.security.web.authentication
        .WebAuthenticationDetailsSource;

import org.springframework.stereotype.Component;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final CustomUserDetailsService userDetailsService;

    public JwtFilter(
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException, IOException {

        // Step 1 - Read authorization header

        String authHeader =
                request.getHeader("Authorization");

        // Step 2 - Check bearer token

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);

            return;
        }

        // Step 3 - Extract JWT

        String token = authHeader.substring(7);

        try {

            // Step 4 - Validate and extract username

            String username =
                    jwtService.extractUsername(token);

            // Step 5 - Check authentication

            if (username != null &&
                    SecurityContextHolder.getContext()
                            .getAuthentication() == null) {

                // Step 6 - Load user from database

                UserDetails userDetails =
                        userDetailsService
                                .loadUserByUsername(username);

                // Step 7 - Create authentication object

                UsernamePasswordAuthenticationToken
                        authentication =
                        new UsernamePasswordAuthenticationToken(

                                userDetails,

                                null,

                                userDetails.getAuthorities()
                        );

                // Step 8 - Add request details

                authentication.setDetails(

                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                // Step 9 - Save authentication

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
            }

        } catch (JwtException |
                 IllegalArgumentException |
                 UsernameNotFoundException exception) {

            SecurityContextHolder.clearContext();

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            response.setContentType("application/json");

            response.getWriter().write(
                    "{\"message\":\"Invalid or expired token\"}"
            );

            return;
        }

        // Step 10 - Continue request

        filterChain.doFilter(request, response);
    }
}