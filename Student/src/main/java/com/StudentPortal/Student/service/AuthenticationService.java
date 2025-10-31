package com.StudentPortal.Student.service;

import com.StudentPortal.Student.dto.AuthRequest;
import com.StudentPortal.Student.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    // Dummy authentication for demonstration
    public UserDTO authenticate(AuthRequest request) {
        // In a real app, check user credentials from DB
        if ("admin".equals(request.getUsername()) && "password".equals(request.getPassword())) {
            return new UserDTO("1", "admin", "ADMIN");
        }
        if ("student".equals(request.getUsername()) && "password".equals(request.getPassword())) {
            return new UserDTO("2", "student", "STUDENT");
        }
        return null; // Authentication failed
    }
}

