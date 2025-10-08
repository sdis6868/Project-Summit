package com.ecommerce.user_service.controller;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.dto.response.ResponseDTO;
import com.ecommerce.user_service.service.api.UserService;
import com.ecommerce.user_service.util.Role;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.UUID;

@Controller
public class UserController extends BaseController {

    private final UserService userService;

    public UserController(@Qualifier("UserService") UserService userService) {
        this.userService = userService;
    }

    // ------------------- Queries -------------------

    @QueryMapping
    public ResponseDTO<?> getUsers(@Argument Role role, @Argument int page, @Argument int size) {
        Page<UserResponseDTO> userPage = userService.findAll(role,page-1, size);
        return paged(userPage);
    }

    @QueryMapping
    public ResponseDTO<UserResponseDTO> getUserByUserID(@Valid @Argument UUID userId) {
        UserResponseDTO categoryResponseDTO = userService.findById(userId);
        return ok(categoryResponseDTO, null);
    }

    // ------------------- Mutations -------------------

    @MutationMapping
    public ResponseDTO<UserResponseDTO> createUser(@Valid @Argument("input") UserRequestDTO userRequestDTO) {
        UserResponseDTO categoryResponseDTO = userService.create(userRequestDTO);
        return created(categoryResponseDTO);
    }

    @MutationMapping
    public ResponseDTO<UserResponseDTO> updateUser(@Valid @Argument("input") UserRequestDTO userRequestDTO) {
        UserResponseDTO categoryResponseDTO = userService.update(userRequestDTO);
        return ok(categoryResponseDTO, null);
    }

    @MutationMapping
    public ResponseDTO<Void> deleteUser(@Valid @Argument UUID userId) {
        userService.delete(userId);
        return ok(null, null);
    }
}
