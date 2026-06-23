package com.example.notification.listener;

import com.example.config.Topics;
import com.example.config.dto.event.UserEvent;
import com.example.notification.method.EmailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserRegistrationListener {

    private final EmailSender emailSender;

    @KafkaListener(topics = Topics.USER_REGISTRATION, groupId = "notification-group")
    public void handleUserRegisteredEvent(UserEvent event) {
        emailSender.sendWelcomeEmail(event.getEmail(), event.getUsername());
    }

}
