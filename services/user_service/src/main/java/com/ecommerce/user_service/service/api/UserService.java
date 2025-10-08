package com.ecommerce.user_service.service.api;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;

import java.util.UUID;

public interface UserService extends BaseService<UserRequestDTO, UUID, UserResponseDTO> {

}
