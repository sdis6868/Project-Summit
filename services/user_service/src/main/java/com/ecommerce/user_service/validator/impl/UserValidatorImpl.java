package com.ecommerce.user_service.validator.impl;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.exception.AlreadyExistException;
import com.ecommerce.user_service.exception.ResourceNotFoundException;
import com.ecommerce.user_service.repo.UserRepository;
import com.ecommerce.user_service.validator.api.UserValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@Qualifier("UserValidator")
public class UserValidatorImpl implements UserValidator {

    private final UserRepository userRepository;

    public UserValidatorImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void getValidator(UUID input){
        if (!userRepository.existsById(input)) {
            throw new ResourceNotFoundException("User not found");
        }
    }
    public void postValidator(UserRequestDTO userRequestDTO){
        if (userRepository.existsByEmail(userRequestDTO.getEmail())) {
            throw new AlreadyExistException("User already exists");
        }
    }
    public void patchValidator(UserRequestDTO userRequestDTO){
        if (!userRepository.findById(userRequestDTO.getUserId()).isPresent()) {
            throw new ResourceNotFoundException("User not found");
        }
    }

    public void deleteValidator(UUID input){
        if (!userRepository.existsById(input)) {
            throw new ResourceNotFoundException("User not found");
        }
    }
}
