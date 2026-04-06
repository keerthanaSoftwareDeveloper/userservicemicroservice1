package com.example.UserService.service;

import com.example.UserService.model.User;
import com.example.UserService.repo.UserRegisterRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.Extension;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

@Mock
    private UserRegisterRepository userRegisterRepository;

@InjectMocks
    private UserRegisterService userRegisterService;

    @Test
    void testSaveUserSuccess() {
        User user = new User();
        user.setUsername("keerthana");
        user.setPassword("password");
        user.setEmail("keerthana@gmail.com");
        when(userRegisterRepository.save(user)).thenReturn(user);
        User result = userRegisterService.createUser(user).getData();
        assertEquals("keerthana", result.getUsername());
    }

}
