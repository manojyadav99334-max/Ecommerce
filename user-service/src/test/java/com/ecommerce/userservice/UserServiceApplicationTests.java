package com.ecommerce.userservice;

import com.ecommerce.userservice.dto.UserCreateRequestDto;
import com.ecommerce.userservice.dto.UserResponseDto;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.mapper.AuthMapper;
import com.ecommerce.userservice.mapper.UserMapper;
import com.ecommerce.userservice.repository.UserRepository;
import com.ecommerce.userservice.service.impl.impl.UserServiceImpl;
import com.ecommerce.userservice.util.JwtUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class UserServiceApplicationTests {

    @Mock
    private UserMapper userMapper;
    @Mock
    private UserRepository userRepo;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private AuthMapper authMapper;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void register_Success() {
        // 1. Arrange: Set up inputs and expected outputs
        UserCreateRequestDto requestDto = new UserCreateRequestDto();
        requestDto.setEmail("hello@gmail.com");
        requestDto.setPassword("password123");

        User user = new User();
        user.setEmail("hello@gmail.com"); // Matched to DTO

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setEmail("hello@gmail.com");

        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(1L);
        responseDto.setEmail("hello@gmail.com");

        // 2. Mocking: Tell the fake dependencies what to return
        when(userRepo.existsByEmail(requestDto.getEmail())).thenReturn(false);
        when(userMapper.toEntity(requestDto)).thenReturn(user);
        when(userRepo.save(user)).thenReturn(savedUser);
        when(userMapper.dto(savedUser)).thenReturn(responseDto);

        // 3. Act: Call the real method inside the service
        UserResponseDto result = userService.register(requestDto);

        // 4. Assert & Verify: Check the results and interactions
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("hello@gmail.com", result.getEmail());

        verify(userRepo, times(1)).existsByEmail(requestDto.getEmail());
        verify(userRepo, times(1)).save(user);
        verify(userMapper, times(1)).toEntity(requestDto);
    }

    @Test
    void contextLoads() {
    }

}
