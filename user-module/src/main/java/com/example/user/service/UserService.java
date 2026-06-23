package com.example.user.service;

import com.example.config.Topics;
import com.example.config.dto.event.UserEvent;
import com.example.config.dto.request.UserRegistrationRequest;
import com.example.config.dto.request.UserUpdateRequest;
import com.example.config.dto.response.UserResponse;
import com.example.user.model.User;
import com.example.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final KafkaTemplate<String, UserEvent> kafkaTemplate;

    @Transactional
    public UserResponse createUser(UserRegistrationRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setAge(request.getAge());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User saved = userRepository.save(user);
        UserEvent event = UserEvent.builder()
                .username(saved.getUsername())
                .age(saved.getAge())
                .email(saved.getEmail())
                .registeredAt(saved.getRegisteredAt())
                .updatedAt(saved.getUpdatedAt())
                .type(UserEvent.EventType.REGISTRATION)
                .build();

        kafkaTemplate.send(Topics.USER_REGISTRATION, event);
        log.info("Published registration event for user {}", saved.getId());

        return UserResponse.builder()
                .username(saved.getUsername())
                .age(saved.getAge())
                .email(saved.getEmail())
                .registeredAt(saved.getRegisteredAt())
                .updatedAt(saved.getUpdatedAt())
                .build();
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow();

        return UserResponse.builder()
                .username(user.getUsername())
                .age(user.getAge())
                .email(user.getEmail())
                .registeredAt(user.getRegisteredAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    @Transactional
    public UserResponse updateUserById(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id).orElseThrow();
        user.setUsername(request.getUsername());
        user.setAge(request.getAge());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User saved = userRepository.save(user);

        return UserResponse.builder()
                .username(saved.getUsername())
                .age(saved.getAge())
                .email(saved.getEmail())
                .registeredAt(user.getRegisteredAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    @Transactional
    public void deleteUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        userRepository.delete(user);

        UserEvent event = UserEvent.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .type(UserEvent.EventType.DELETION)
                .build();

        kafkaTemplate.send(Topics.USER_DELETION, event);
        log.info("Published deletion event for user {}", id);
    }

}
