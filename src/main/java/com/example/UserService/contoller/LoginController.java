package com.example.UserService.contoller;

import com.example.UserService.common.APIResponse;
import com.example.UserService.dto.LoginDto;
import com.example.UserService.model.User;
import com.example.UserService.repo.UserRegisterRepository;
import com.example.UserService.security.JwtService;
import com.example.UserService.service.UserRegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UserRegisterRepository userRepository;

    @Autowired
    private UserRegisterService userService;

//    @Autowired
//    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;



    @PostMapping("/login")
    public ResponseEntity<APIResponse<Map<String, Object>>> login(
            @RequestBody LoginDto body) {

        APIResponse<Map<String, Object>> response = new APIResponse<>();

        Optional<User> optionalUser =
                userService.findByUsername(body.getUsername());

        if (optionalUser.isEmpty()) {
            return unauthorizedResponse(response);
        }

        User user = optionalUser.get();

        if (!Objects.equals(body.getPassword(), user.getPassword())) {
            return unauthorizedResponse(response);
        }

        String token = jwtService.generateToken(user.getUsername());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());

        response.setStatus(HttpStatus.OK.value());
        response.setMessage("LOGIN SUCCESSFUL");
        response.setData(data);

        return ResponseEntity.ok(response);
    }

    private ResponseEntity<APIResponse<Map<String, Object>>> unauthorizedResponse(
            APIResponse<Map<String, Object>> response) {

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setMessage("INVALID USERNAME OR PASSWORD");
        response.setData(null);

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(response);
    }
}





