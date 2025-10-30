package com.kiyan.trading.controller;

import com.kiyan.trading.dto.LoginDto;
import com.kiyan.trading.model.User;
import com.kiyan.trading.response.AuthResponse;
import com.kiyan.trading.service.TwoFactorOTPServiceImpl;
import com.kiyan.trading.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService userService;
    private final TwoFactorOTPServiceImpl twoFactorOTPService;

    public AuthController(AuthService userService, TwoFactorOTPServiceImpl twoFactorOTPService) {
        this.twoFactorOTPService = twoFactorOTPService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User user) {
        try {
            var registeredUser = userService.registerUser(user);
            return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginDto loginDto) {
        try {
            var authResponse = userService.login(loginDto);
            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/verify-otp/{otp}")
    public ResponseEntity<AuthResponse> verifyOtp(@PathVariable String otp, @RequestParam String id) {
        try {
            var authResponse = twoFactorOTPService.verifyOtp(otp, id);
            return ResponseEntity.ok(authResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
