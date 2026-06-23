package com.example.config.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private String username;
    private Integer age;
    private String email;
    private LocalDateTime registeredAt;
    private LocalDateTime updatedAt;;


}
