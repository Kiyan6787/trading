package com.kiyan.trading.controller;

import com.kiyan.trading.model.User;
import com.kiyan.trading.model.VerificationType;
import com.kiyan.trading.service.*;
import com.kiyan.trading.utils.OtpUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserServiceInterface userService;
    private final EmailService emailService;
    private final VerificationCodeService verificationCodeService;

    public UserController(UserServiceImpl userService, EmailService emailService,
                          VerificationCodeService verificationCodeService) {
        this.verificationCodeService = verificationCodeService;
        this.emailService = emailService;
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ResponseEntity<User> getUserProfile(@RequestHeader("Authorization") String token) {
        try {
            var user = userService.findUserProfileByJwt(token);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("/verification/{verificationType}/send-otp")
    public ResponseEntity<Void> sendVerificationOtp(@PathVariable VerificationType verificationType,
                                                    @RequestHeader("Authorization") String token) {
        try {
            var user = userService.findUserProfileByJwt(token);
            var vCode = verificationCodeService.getVerificationCodeByUser(user.getId());

            if (vCode != null) {
                verificationCodeService.deleteVerificationCode(vCode);
            }

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

//    @PatchMapping("/2fa/enable")
//    public ResponseEntity<User> enableTwoFactorAuth(@RequestHeader("Authorization") String token) {
//        try {
//            var user = userService.findUserProfileByJwt(token);
//            var res = userService.enableTwoFactorAuth(VerificationType.EMAIL, user.getEmail(), user);
//            emailService.sendVerificationEmail(user.getEmail(), OtpUtils.generateOtp());
//            return ResponseEntity.ok(res);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
//        }
//    }
}
