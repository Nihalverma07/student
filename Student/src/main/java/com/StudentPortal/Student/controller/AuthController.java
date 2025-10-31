package com.StudentPortal.Student.controller;

import com.StudentPortal.Student.dto.AuthRequest;
import com.StudentPortal.Student.dto.UserDTO;
import com.StudentPortal.Student.service.AuthenticationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public UserDTO login(@RequestBody AuthRequest request) {
        return authenticationService.authenticate(request);
    }
}
