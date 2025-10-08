package com.ecommerce.user_service.util.helper;

import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.mapper.api.UserMapper;
import com.ecommerce.user_service.service.impl.S3Service;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class UserResponseDTOHelper {

    private static final Duration PRESIGNED_URL_DURATION = Duration.ofMinutes(30);

    private final UserMapper userMapper;
    private final S3Service s3Service;

    public UserResponseDTOHelper(
            @Qualifier("UserMapper") UserMapper userMapper,
            S3Service s3Service) {
        this.userMapper = userMapper;
        this.s3Service = s3Service;
    }

    public UserResponseDTO toUserResponseDTOWithPresignedUrl(User user, boolean isPutUrl) {
        UserResponseDTO dto = userMapper.entityToResponseDto(user);

        String url = isPutUrl
                ? s3Service.generatePresignedPutUrl(user.getUserId().toString(), PRESIGNED_URL_DURATION)
                : s3Service.generatePresignedGetUrl(user.getUserId().toString(), PRESIGNED_URL_DURATION);

        dto.setImgUrl(url);
        log.info("Prepared UserResponseDTO with presigned URL for userId: {}", user.getUserId());
        return dto;
    }
}
