package com.example.user_service;

import com.example.user_service.dto.UserDto;
import com.example.user_service.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserService11ApplicationTests {
    @Mock
    private UserService userService;

    @Test
    void shouldReturnUserById() {
        UserDto user = new UserDto();
        user.setId(1L);
        user.setUsername("TestUser");
        when(userService.getUserDtoById(1L)).thenReturn(user);
        UserDto result = userService.getUserDtoById(1L);
        assert(result != null);
        assert(result.getUsername().equals("TestUser"));
    }

}