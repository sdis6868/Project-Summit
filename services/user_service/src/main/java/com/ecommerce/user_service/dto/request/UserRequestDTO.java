package com.ecommerce.user_service.dto.request;

import com.ecommerce.user_service.util.Role;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {

    @NotNull(message = "UserId is required")
    private UUID userId;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    private Role role;

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name must not exceed 100 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100, message = "Last name must not exceed 100 characters")
    private String lastName;

    @Pattern(
            regexp = "^(\\+?[0-9]{7,15})$",
            message = "Phone number must be valid and between 7 to 15 digits"
    )
    private String phone;
    private String imgUrl;

    @Size(max = 255, message = "Address must not exceed 255 characters")
    private String address;

    private Map<String, Object> attributes;
}
