package com.hirogigames.hgemail.service;

import com.hirogigames.hgemail.dto.VerificationEmailRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String fromAddress;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendVerificationEmail(VerificationEmailRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(request.getTo());
        message.setSubject("Verify your Hirogi Games account");
        message.setText(
            "Hi " + request.getUsername() + ",\n\n"
                + "Thanks for registering with Hirogi Games. Please verify your email by visiting the link below:\n\n"
                + request.getVerificationLink()
                + "\n\nIf you didn't create this account, you can ignore this email."
        );
        mailSender.send(message);
    }
}
