package com.ecommerce.user_service.mapper.api;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.entity.User;

public interface UserMapper extends BaseMapper<UserRequestDTO, User, UserResponseDTO>{

}
