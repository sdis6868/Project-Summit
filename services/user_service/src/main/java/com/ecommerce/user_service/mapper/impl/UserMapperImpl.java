package com.ecommerce.user_service.mapper.impl;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.entity.UserAttribute;
import com.ecommerce.user_service.exception.ResourceNotFoundException;
import com.ecommerce.user_service.mapper.api.UserMapper;
import com.ecommerce.user_service.repo.UserRepository;
import com.ecommerce.user_service.util.VarList;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@Qualifier("UserMapper")
@Slf4j
public class UserMapperImpl implements UserMapper {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public UserMapperImpl(ModelMapper modelMapper, UserRepository userRepository) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }

    public User dtoToEntity(UserRequestDTO userRequestDTO) {
        log.error(userRequestDTO.toString());

        User user = modelMapper.map(userRequestDTO, User.class);
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        user.setCreatedAt(timestamp);
        user.setUpdatedAt(timestamp);

        if (userRequestDTO.getAttributes() != null) {
            Set<UserAttribute> attrs = userRequestDTO.getAttributes().entrySet().stream()
                    .map(entry -> {
                        UserAttribute ua = new UserAttribute();
                        ua.setAttributeName(entry.getKey());
                        ua.setAttributeValue(entry.getValue() != null ? entry.getValue().toString() : null);
                        ua.setUser(user);
                        return ua;
                    })
                    .collect(Collectors.toSet());
            user.setAttributes(attrs);
        }
        return user;
    }


    public User dtoToEntityUpdate(UserRequestDTO userRequestDTO){
        User existingUser = userRepository.findById(userRequestDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id"));

        modelMapper.getConfiguration().setSkipNullEnabled(true);
        modelMapper.map(userRequestDTO, existingUser);

        existingUser.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

        if (userRequestDTO.getAttributes() != null) {
            existingUser.getAttributes().removeIf(attr -> !userRequestDTO.getAttributes().containsKey(attr.getAttributeName()));

            userRequestDTO.getAttributes().forEach((key, value) -> {
                UserAttribute existingAttr = existingUser.getAttributes().stream()
                        .filter(attr -> attr.getAttributeName().equals(key))
                        .findFirst()
                        .orElse(null);

                if (existingAttr != null) {
                    existingAttr.setAttributeValue(value != null ? value.toString() : null);
                } else {
                    UserAttribute newAttr = new UserAttribute();
                    newAttr.setAttributeName(key);
                    newAttr.setAttributeValue(value != null ? value.toString() : null);
                    newAttr.setUser(existingUser);
                    existingUser.getAttributes().add(newAttr);
                }
            });
        }

        return existingUser;

    }


    public UserRequestDTO entityToDto(User user){
        UserRequestDTO dto = modelMapper.map(user, UserRequestDTO.class);

        if (user.getAttributes() != null) {
            Map<String, Object> attrMap = user.getAttributes().stream()
                    .collect(Collectors.toMap(UserAttribute::getAttributeName, UserAttribute::getAttributeValue));
            dto.setAttributes(attrMap);
        }

        return dto;
    }
    public UserResponseDTO entityToResponseDto(User user){
        UserResponseDTO responseDTO = modelMapper.map(user, UserResponseDTO.class);
        if (user.getAttributes() != null) {
            Map<String, Object> attrMap = user.getAttributes().stream()
                    .collect(Collectors.toMap(UserAttribute::getAttributeName, UserAttribute::getAttributeValue));
            responseDTO.setAttributes(attrMap);
        }
        return responseDTO;
    }

}
