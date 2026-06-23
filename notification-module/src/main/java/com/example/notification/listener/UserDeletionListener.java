package com.example.notification.listener;

import com.example.config.Topics;
import com.example.config.dto.event.UserEvent;
import com.example.notification.method.EmailSender;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserDeletionListener {

    private final EmailSender emailSender;

    @KafkaListener(topics = Topics.USER_DELETION, groupId = "notification-group")
    public void handleUserDeletionEvent(UserEvent event) {
        emailSender.sendFarewellEmail(event.getEmail(), event.getUsername());
    }

}
