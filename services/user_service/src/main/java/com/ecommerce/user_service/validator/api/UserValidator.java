package com.ecommerce.user_service.validator.api;

import com.ecommerce.user_service.dto.request.UserRequestDTO;

import java.util.UUID;

public interface UserValidator extends BaseValidator<UserRequestDTO, UUID> {

}
