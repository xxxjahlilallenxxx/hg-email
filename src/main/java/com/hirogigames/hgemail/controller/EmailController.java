package com.hirogigames.hgemail.controller;

import com.hirogigames.hgemail.dto.VerificationEmailRequest;
import com.hirogigames.hgemail.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/verification")
    public ResponseEntity<Void> sendVerificationEmail(@Valid @RequestBody VerificationEmailRequest request) {
        emailService.sendVerificationEmail(request);
        return ResponseEntity.accepted().build();
    }
}
