//package com.example.UserService;
//
//import com.example.UserService.model.User;
//import com.example.UserService.repo.UserRegisterRepository;
//import com.example.UserService.service.UserRegisterService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.List;
//
//import static org.springframework.test.util.AssertionErrors.assertEquals;
//
//@ExtendWith(MockitoExtension.class)
//@SpringBootTest
//public class TestJava {
//    @Mock
//    public UserRegisterRepository UserRegisterRepository;
//
//    @InjectMocks
//    public UserRegisterService userRegisterService;
////    @Autowired
////    private UserRegisterRepository userRegisterRepository;
//
//    @Test
//    public void testRegisterUser() {
//        User req = new User();
//        req.setUsername("username");
//        req.setPassword("password");
//        req.setEmail("email");
//        req.setPhone("phone");
//
//       Mockito.when(UserRegisterRepository.findByEmail(req.getEmail())).thenReturn(List.of(req));
//        List<User> res =   userRegisterService.findByEmail(req.getEmail());
//        assertEquals("found",req.getEmail(),res.get(0).getEmail());
//    }
//}
