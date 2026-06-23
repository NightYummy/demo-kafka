package com.example.config.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEvent {

    private String username;
    private Integer age;
    private String email;
    private LocalDateTime registeredAt;
    private LocalDateTime updatedAt;
    private EventType type;

    public enum EventType {

        REGISTRATION,
        DELETION;

    }

}
