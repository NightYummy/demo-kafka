package com.example.notification.method;

import com.example.notification.MessageTemplates;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailSender {

    private final JavaMailSender mailSender;

    public void sendWelcomeEmail(String to, String username) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("no-reply@example.com");
        message.setTo(to);
        message.setSubject("Welcome to our service, " + username + "!");
        message.setText(MessageTemplates.WELCOME_MESSAGE);

        mailSender.send(message);
        log.info("Welcome email sent to {}", to);
    }

    public void sendFarewellEmail(String to, String username) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("no-reply@example.com");
        message.setTo(to);
        message.setSubject("We're sorry that you are leaving, " + username + "!");
        message.setText(MessageTemplates.FAREWELL_MESSAGE);

        mailSender.send(message);
        log.info("Farewell email sent to {}", to);
    }

}
