package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.LoginResponse;
import com.example.demo.dto.SignUpRequest;
import com.example.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    private final Long adminUserId;

    public AuthController(AuthService authService, @Value("${ADMIN_USER_ID:0}") Long adminUserId) {
        this.adminUserId = adminUserId;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        var user = authService.getUser(request.getUsername(), request.getPassword());

        if (user != null) {
            return ResponseEntity.ok(
                    new LoginResponse(
                            user.getUserId(),
                            user.getUsername(),
                            "success",
                            adminUserId > 0 && adminUserId.equals(user.getUserId())
                    )
            );
        } else {
            return ResponseEntity.status(401)
                    .body(new LoginResponse(null, null, "invalid credentials", false));
        }
    }


    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequest request) {
        authService.signUp(request);
        return ResponseEntity.ok("User registered successfully");
    }
}
