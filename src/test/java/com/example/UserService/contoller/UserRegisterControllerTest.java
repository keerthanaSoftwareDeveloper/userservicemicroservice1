package com.example.UserService.contoller;

import com.example.UserService.UserData;
import com.example.UserService.model.User;
import com.example.UserService.service.UserRegisterService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;


@WebMvcTest(UserRegisterController.class)
public class UserRegisterControllerTest {



        @Autowired
        private MockMvc mockMvc;

        @MockitoBean
        private UserRegisterService userService;

        @Test
        void testCreateUserSuccess() throws Exception {
            UserData user = new UserData();
            user.setId(1L);
            user.setUsername("keerthana");

            when(userService.findByIdS(1L)).thenReturn((Optional<UserData>) Optional.of(user));




        }




}
