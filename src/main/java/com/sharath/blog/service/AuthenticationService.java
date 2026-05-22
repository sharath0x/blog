package com.sharath.blog.service;


import com.sharath.blog.domain.dto.AuthResponse;
import com.sharath.blog.domain.dto.LoginRequest;
import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {

    UserDetails authenticate(String email, String password);
    String generateToken(UserDetails userDetails);
    UserDetails validateToken(String token);
}