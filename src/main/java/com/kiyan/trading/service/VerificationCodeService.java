package com.kiyan.trading.service;

import com.kiyan.trading.model.User;
import com.kiyan.trading.model.VerificationCode;
import com.kiyan.trading.model.VerificationType;
import com.kiyan.trading.repository.VerificationCodeRepository;
import org.springframework.stereotype.Service;

public interface VerificationCodeService {
    VerificationCode sendVerificationCode(User user, VerificationType verificationType);
    VerificationCode getVerificationCodeById(Long id);
    VerificationCode getVerificationCodeByUser(Long userId);
    void deleteVerificationCode(VerificationCode verificationCode);
}
