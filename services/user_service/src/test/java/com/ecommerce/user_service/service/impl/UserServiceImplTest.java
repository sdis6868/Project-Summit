package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.request.UserRequestDTO;
import com.ecommerce.user_service.dto.response.UserResponseDTO;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.InternalException;
import com.ecommerce.user_service.mapper.api.UserMapper;
import com.ecommerce.user_service.repo.UserRepository;
import com.ecommerce.user_service.util.Role;
import com.ecommerce.user_service.util.helper.UserResponseDTOHelper;
import com.ecommerce.user_service.validator.api.UserValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @InjectMocks
    private UserServiceImpl userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserValidator userValidator;

    @Mock
    private UserMapper userMapper;

    @Mock
    private UserResponseDTOHelper userResponseDTOHelper;

    private UserRequestDTO requestDTO;
    private User user;
    private UserResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        requestDTO = new UserRequestDTO();
        requestDTO.setUserId(UUID.randomUUID());
        requestDTO.setRole(Role.CUSTOMER);

        user = new User();
        user.setUserId(requestDTO.getUserId());
        user.setRole(Role.CUSTOMER);

        responseDTO = new UserResponseDTO();
        responseDTO.setUserId(requestDTO.getUserId());
        responseDTO.setRole(requestDTO.getRole());
    }

    @Test
    void testCreateUser() {
        when(userMapper.dtoToEntity(requestDTO)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(user, true)).thenReturn(responseDTO);

        UserResponseDTO result = userService.create(requestDTO);

        assertNotNull(result);
        assertEquals(requestDTO.getUserId(), result.getUserId());

        verify(userValidator, times(1)).postValidator(requestDTO);
        verify(userRepository, times(1)).save(user);
        verify(userResponseDTOHelper, times(1)).toUserResponseDTOWithPresignedUrl(user, true);
    }

    @Test
    void testUpdateUser() {
        when(userMapper.dtoToEntityUpdate(requestDTO)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(user, true)).thenReturn(responseDTO);

        UserResponseDTO result = userService.update(requestDTO);

        assertNotNull(result);
        assertEquals(requestDTO.getUserId(), result.getUserId());

        verify(userValidator, times(1)).patchValidator(requestDTO);
        verify(userRepository, times(1)).save(user);
        verify(userResponseDTOHelper, times(1)).toUserResponseDTOWithPresignedUrl(user, true);
    }

    @Test
    void testDeleteUser() {
        UUID userId = UUID.randomUUID();
        user.setUserId(userId);

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        assertDoesNotThrow(() -> userService.delete(userId));

        verify(userValidator, times(1)).deleteValidator(userId);
        verify(userRepository, times(1)).delete(user);
    }

    @Test
    void testDeleteUser_NotFound() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(InternalException.class, () -> userService.delete(userId));

        verify(userValidator, times(1)).deleteValidator(userId);
        verify(userRepository, never()).delete(any());
    }

    @Test
    void testFindById() {
        UUID userId = requestDTO.getUserId();
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        when(userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(user, false)).thenReturn(responseDTO);

        UserResponseDTO result = userService.findById(userId);

        assertNotNull(result);
        assertEquals(userId, result.getUserId());

        verify(userValidator, times(1)).getValidator(userId);
    }

    @Test
    void testFindById_NotFound() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        assertThrows(InternalException.class, () -> userService.findById(userId));

        verify(userValidator, times(1)).getValidator(userId);
    }

    @Test
    void testFindAll_ForAllRoles() {
        for (Role role : Role.values()) {
            User roleUser = new User();
            roleUser.setUserId(UUID.randomUUID());
            roleUser.setRole(role);

            List<User> userList = Collections.singletonList(roleUser);
            Page<User> page = new PageImpl<>(userList);

            when(userRepository.findByRole(role, PageRequest.of(0, 10))).thenReturn(page);

            UserResponseDTO dto = new UserResponseDTO();
            dto.setUserId(roleUser.getUserId());
            dto.setRole(role);

            when(userResponseDTOHelper.toUserResponseDTOWithPresignedUrl(roleUser, false))
                    .thenReturn(dto);

            Page<UserResponseDTO> result = userService.findAll(role, 0, 10);

            assertNotNull(result);
            assertEquals(1, result.getTotalElements());
            assertEquals(roleUser.getUserId(), result.getContent().get(0).getUserId());
            assertEquals(role, result.getContent().get(0).getRole());
        }
    }
}
