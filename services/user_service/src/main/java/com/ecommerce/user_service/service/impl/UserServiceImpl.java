package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.InternalException;
import com.ecommerce.user_service.mapper.api.UserMapper;
import com.ecommerce.user_service.repo.UserRepository;
import com.ecommerce.user_service.service.api.UserService;
import com.ecommerce.user_service.util.Role;
import com.ecommerce.user_service.util.helper.UserResponseDTOHelper;
import com.ecommerce.user_service.validator.api.UserValidator;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
@Slf4j
@Qualifier("UserService")
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;
    private final UserMapper userMapper;
    private final UserResponseDTOHelper userResponseDTOHelper;

    public UserServiceImpl(UserRepository userRepository,
                           @Qualifier("UserValidator") UserValidator userValidator,
                           @Qualifier("UserMapper") UserMapper userMapper,
                           UserResponseDTOHelper userResponseDTOHelper) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
        this.userMapper = userMapper;
        this.userResponseDTOHelper = userResponseDTOHelper;
    }

    @Override
    public UserResponseDTO create(UserRequestDTO requestDTO) {
        log.info("Creating new user with ID: {}", requestDTO.getUserId());
        userValidator.postValidator(requestDTO);

        User user = userMapper.dtoToEntity(requestDTO);
        user.setImgUrl(requestDTO.getUserId().toString());
        User savedUser = userRepository.save(user);

        return userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(savedUser, true);
    }

    @Override
    public UserResponseDTO update(UserRequestDTO requestDTO) {
        log.info("Updating user with ID: {}", requestDTO.getUserId());
        userValidator.patchValidator(requestDTO);

        User user = userMapper.dtoToEntityUpdate(requestDTO);
        user.setImgUrl(requestDTO.getUserId().toString());
        User savedUser = userRepository.save(user);

        return userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(savedUser, true);
    }

    @Override
    public void delete(UUID id) {
        log.warn("Deleting user with ID: {}", id);
        userValidator.deleteValidator(id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new InternalException("Internal Server Error"));

        userRepository.delete(user);
        log.info("User deleted successfully with ID: {}", id);
    }

    @Override
    public UserResponseDTO findById(UUID id) {
        log.debug("Fetching user with ID: {}", id);
        userValidator.getValidator(id);

        User user = userRepository.findById(id)
                .orElseThrow(() -> new InternalException("User not found with ID: " + id));

        return userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(user, false);
    }

    @Override
    public Page<UserResponseDTO> findAll(Role userRole, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<User> users = userRepository.findByRole(userRole, pageRequest);

        return users.map(user -> userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(user, false));
    }
}
