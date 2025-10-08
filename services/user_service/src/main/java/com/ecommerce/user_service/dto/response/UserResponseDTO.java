package com.ecommerce.user_service.dto.response;

import com.ecommerce.user_service.util.Role;
import lombok.*;

import java.sql.Timestamp;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private UUID userId;
    private String email;
    private Role role;
    private String firstName;
    private String lastName;
    private String phone;
    private String imgUrl;
    private String address;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    private Map<String, Object> attributes;
}

