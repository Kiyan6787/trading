package com.kiyan.trading.model;

import jakarta.persistence.Entity;

public class TwoFactorAuth {
    private boolean isEnabled = false;
    private VerificationType sendTo = VerificationType.EMAIL;

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    public VerificationType getSendTo() {
        return sendTo;
    }

    public void setSendTo(VerificationType sendTo) {
        this.sendTo = sendTo;
    }
}
