package com.kiyan.trading.service;

import com.kiyan.trading.config.JwtProvider;
import com.kiyan.trading.dto.LoginDto;
import com.kiyan.trading.exceptions.EmailExistsException;
import com.kiyan.trading.model.TwoFactorOTP;
import com.kiyan.trading.model.User;
import com.kiyan.trading.repository.UserRepository;
import com.kiyan.trading.response.AuthResponse;
import com.kiyan.trading.utils.OtpUtils;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final CustomUserDetailsService userDetailsService;
    private final TwoFactorOTPService twoFactorOTPService;
    private final EmailService emailService;

    public AuthService(UserRepository userRepository, CustomUserDetailsService userDetailsService, TwoFactorOTPService twoFactorOTPService,
                       EmailService emailService) {
        this.emailService = emailService;
        this.twoFactorOTPService = twoFactorOTPService;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
    }

    public AuthResponse registerUser(User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser != null) {
            throw new EmailExistsException("Email with this email already exists");
        }

        User newUser = new User();
        newUser.setFullName(user.getFullName());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(user.getPassword());
        userRepository.save(newUser);

        Authentication auth = new UsernamePasswordAuthenticationToken(
                user.getEmail(), user.getPassword());
        SecurityContextHolder.getContext().setAuthentication(auth);
        String jwt = JwtProvider.generateToken(auth);
        AuthResponse res = new AuthResponse();
        res.setToken(jwt);
        res.setStatus(true);
        res.setMessage("User registered successfully");

        return res;
    }

    public AuthResponse login(LoginDto loginDto) {
        Authentication auth = authenticate(loginDto.getEmail(), loginDto.getPassword());
        SecurityContextHolder.getContext().setAuthentication(auth);
        String jwt = JwtProvider.generateToken(auth);

        User user = userRepository.findByEmail(loginDto.getEmail());

        if (loginDto.getTwoFactorAuth().isEnabled()) {
            AuthResponse res = new AuthResponse();
            res.setMessage("2FA is enabled");
            res.setTwoFactorAuthEnabled(true);
            String otp = OtpUtils.generateOtp();

            TwoFactorOTP old2FAOtp = twoFactorOTPService.findByUser(user.getId());
            if (old2FAOtp != null) {
                twoFactorOTPService.deleteTwoFactorOtp(old2FAOtp);
            }

            TwoFactorOTP new2FAOtp = twoFactorOTPService.createTwoFactorOtp(user, otp, jwt);
            emailService.sendVerificationEmail(loginDto.getEmail(), otp);

            res.setSession(new2FAOtp.getId());
            // In a real application, you would send the OTP to the user's email or phone number
            return res;
        }

        AuthResponse res = new AuthResponse();
        res.setToken(jwt);
        res.setStatus(true);
        res.setMessage("User logged in successfully");

        return res;
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid email or password");
        }

        if (!userDetails.getPassword().equals(password)) {
            throw new BadCredentialsException("Invalid email or password");
        }

        return new UsernamePasswordAuthenticationToken(email, password, userDetails.getAuthorities());
    }
}
