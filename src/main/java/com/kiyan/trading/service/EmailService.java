package com.kiyan.trading.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.MailException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendVerificationEmail(String email, String otp) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Your Verification OTP");
        msg.setText("Your OTP for verification is: " + otp);

        try {
            mailSender.send(msg);
        }
        catch (MailException w) {
            System.out.println("Error sending email: " + w.getMessage());
            throw new MailSendException("Failed to send email to " + email);
        }
    }
}
