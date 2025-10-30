package com.kiyan.trading.service;

import com.kiyan.trading.model.User;
import com.kiyan.trading.model.VerificationType;

public interface UserServiceInterface {

    public User findUserProfileByJwt(String jwt) throws Exception;
    public User findUserByEmail(String email) throws Exception;
    public User findUserById(Long userId) throws Exception;
    public User enableTwoFactorAuth(VerificationType verificationType, String sendTo, User user);
    User updatePassword(User user, String newPassword);
}
