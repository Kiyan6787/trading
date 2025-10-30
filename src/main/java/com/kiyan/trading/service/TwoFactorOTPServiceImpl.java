package com.kiyan.trading.service;

import com.kiyan.trading.model.TwoFactorOTP;
import com.kiyan.trading.model.User;
import com.kiyan.trading.repository.TwoFactorOTPRepository;
import com.kiyan.trading.response.AuthResponse;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TwoFactorOTPServiceImpl implements TwoFactorOTPService{

    private final TwoFactorOTPRepository twoFactorOTPRepository;

    public TwoFactorOTPServiceImpl(TwoFactorOTPRepository twoFactorOTPRepository) {
        this.twoFactorOTPRepository = twoFactorOTPRepository;
    }

    @Override
    public TwoFactorOTP createTwoFactorOtp(User user, String otp, String jwt) {
        UUID uuid = UUID.randomUUID();
        String id = uuid.toString();
        TwoFactorOTP twoFactorOTP = new TwoFactorOTP();
        twoFactorOTP.setOtp(otp);
        twoFactorOTP.setUser(user);
        twoFactorOTP.setJwt(jwt);
        twoFactorOTP.setId(id);

        return twoFactorOTPRepository.save(twoFactorOTP);
    }

    @Override
    public TwoFactorOTP findByUser(Long userId) {
        return twoFactorOTPRepository.findByUserId(userId);
    }

    @Override
    public TwoFactorOTP findById(String id) {
        Optional<TwoFactorOTP> opt = twoFactorOTPRepository.findById(id);
        return opt.orElse(null);
    }

    @Override
    public boolean verifyOtp(TwoFactorOTP twoFactorOTP, String otp) {
        return twoFactorOTP.getOtp().equals(otp);
    }

    @Override
    public void deleteTwoFactorOtp(TwoFactorOTP twoFactorOTP) {
        twoFactorOTPRepository.delete(twoFactorOTP);
    }

    public AuthResponse verifyOtp(String otp, String id) {
        TwoFactorOTP twoFactorOTP = findById(id);
        AuthResponse res = new AuthResponse();

        if (verifyOtp(twoFactorOTP, otp)) {
            res.setStatus(true);
            res.setMessage("OTP verified successfully");
            res.setToken(twoFactorOTP.getJwt());
            res.setTwoFactorAuthEnabled(true);
        } else {
            res.setStatus(false);
            res.setMessage("Invalid OTP");
        }
        return res;
    }
}
