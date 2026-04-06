package com.example.UserService.service;

import com.example.UserService.common.APIResponse;
import com.example.UserService.model.User;
import com.example.UserService.repo.UserRegisterRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserRegisterService {
    private final UserRegisterRepository userRegisterRepository;
    public UserRegisterService(UserRegisterRepository userRegisterRepository) {
        this.userRegisterRepository = userRegisterRepository;
    }

    @CircuitBreaker(name = "userService", fallbackMethod = "createUserFallback")
    public APIResponse<User> createUser(User user) {

        User savedUser = userRegisterRepository.save(user);

        APIResponse<User> response = new APIResponse<>();
        response.setMessage("User created successfully");
        response.setStatus(HttpStatus.ACCEPTED.value());
        response.setData(savedUser);

        return response;
    }

    public Optional<User> findByIdS(Long id) {
        return userRegisterRepository.findById(id);
    }

    public APIResponse<User> createUserFallback(User user, Throwable ex) {

        APIResponse<User> apiResponse = new APIResponse<>();
        apiResponse.setMessage(
                "User service is temporarily unavailable. Please try again later."
        );
        apiResponse.setStatus(HttpStatus.SERVICE_UNAVAILABLE.value());
        apiResponse.setData(null);

        return apiResponse;
    }



    @Cacheable(value = "users", key = "'ALL_USERS'")
    public List<User> findAllList() {
        return userRegisterRepository.findAll();
    }

    @Cacheable(value = "users", key = "#id")
    public Optional<User> findById(Long id) {
        return userRegisterRepository.findById(id);
    }

    @CacheEvict(value = "users", key = "#id")
    @Caching(evict = {
            @CacheEvict(value = "users",key = "#id"),
            @CacheEvict(value = "users",key = "'ALL_USERS'")    })
    public void deleteUser(Long id) {
        userRegisterRepository.deleteById(id);

    }


    public int add(int a, int b) {
        return a + b;
    }


    @CachePut(value = "users", key = "#updatedUser.id")
    public User updateUser(User updatedUser) {
        return userRegisterRepository.save(updatedUser);
    }

    public Optional<User> findByUsername(String userName) {
        return  userRegisterRepository.findByusername(userName);
    }

    @Cacheable(value = "userbymail",key = "#email")
    public List<User> findByEmail(String email) {
        return  userRegisterRepository.findByEmail(email);
    }


}
