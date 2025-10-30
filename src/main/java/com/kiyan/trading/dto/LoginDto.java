package com.kiyan.trading.dto;

import com.kiyan.trading.model.TwoFactorAuth;

public class LoginDto {
    private String email;
    private String password;
    private TwoFactorAuth twoFactorAuth = new TwoFactorAuth();

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public TwoFactorAuth getTwoFactorAuth() {
        return twoFactorAuth;
    }

    public void setTwoFactorAuth(TwoFactorAuth twoFactorAuth) {
        this.twoFactorAuth = twoFactorAuth;
    }
}
