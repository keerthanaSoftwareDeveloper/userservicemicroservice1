package com.example.UserService.contoller;

import com.example.UserService.common.APIResponse;
import com.example.UserService.dto.Payment;
import com.example.UserService.dto.UserEvent;
import com.example.UserService.model.User;
import com.example.UserService.repo.UserRegisterRepository;
import com.example.UserService.service.GenericProducer;
import com.example.UserService.service.UserRegisterService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@CrossOrigin("*")
@RestController
@RequestMapping("userManagement")
public class UserRegisterController {
    private final UserRegisterRepository userRegisterRepository;
    private final UserRegisterService userRegisterService;
    private final GenericProducer genericProducer;

    public UserRegisterController( UserRegisterRepository userRegisterRepository,UserRegisterService userRegisterService,GenericProducer genericProducer) {
        this.userRegisterRepository = userRegisterRepository;
        this.userRegisterService = userRegisterService;
        this.genericProducer = genericProducer;
    }



    @PostMapping("/createUser")
    public APIResponse<User> createUser(@RequestBody User user) {

        APIResponse<User> savedUser = userRegisterService.createUser(user);
        APIResponse<User> response = new APIResponse<>();

        if (savedUser == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "USER CREATION FAILED"
            );

//            response.setStatus(HttpStatus.BAD_REQUEST.value());
//            response.setMessage("USER CREATION FAILED");
//            response.setData(null);
        }

        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("USER CREATED SUCCESSFULLY");
        response.setData(null);

        return response;
    }

@PostMapping(value = "findUserByMail")
public List<User> findUserByMail(@RequestBody User user) {
    List<User> uerList = new ArrayList<>();
        if (Objects.nonNull(user)) {
            uerList = userRegisterService.findByEmail(user.getEmail());
        }
        return uerList;

}
    @PostMapping(value = "/register",consumes = MediaType.APPLICATION_JSON_VALUE)
    public APIResponse<?> register(@RequestBody UserEvent user) {
        APIResponse apiResponse = new APIResponse<>();

       try {
            genericProducer.sendUserEvent(user);
           Payment payment = new Payment(1, "keerthi", "t.nager", "online", "paid");
//           orderKafkaTemplate.send("payment-topic", payment);
            genericProducer.sendPayment(payment);
//            genericProducer.sendString("payment-topic", "Payment request send successfully");

            apiResponse.setMessage("KAFKA MESSAGE SENT SUCCESSFULLY");
            apiResponse.setStatus(HttpStatus.OK.value());
            apiResponse.setData(user);
            return apiResponse;
        }
       catch (Exception e) {
           e.printStackTrace();
           apiResponse.setMessage("KAFKA MESSAGE SENT FAILED");
           apiResponse.setStatus(HttpStatus.BAD_REQUEST.value());
           apiResponse.setData(null);
           return apiResponse;
       }

    }



    @GetMapping("/listOfUser")
    public ResponseEntity<APIResponse<List<User>>> listUsers() {
        APIResponse<List<User>> apiResponse = new APIResponse<>();
        List<User> users = userRegisterService.findAllList();
        if(users != null) {


            apiResponse.setMessage("USER LIST LOADED SUCCESSFULLY");
            apiResponse.setStatus(HttpStatus.OK.value());
            apiResponse.setData(users);
            return ResponseEntity.ok(apiResponse);
        }
        else {
            apiResponse.setMessage("USER LIST LOADED FAILED");
            apiResponse.setStatus(HttpStatus.BAD_REQUEST.value());
            apiResponse.setData(null);
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<?> viewUser(@PathVariable Long id) {
        APIResponse<Object> apiResponse = new APIResponse<>();
        Optional<User> users = userRegisterService.findById(id);
        if(users.isPresent()) {
            apiResponse.setMessage("USER DETAILS LOADED SUCCESSFULLY");
            apiResponse.setStatus(HttpStatus.OK.value());
            apiResponse.setData(users);
            return ResponseEntity.ok(apiResponse);
        }
        else {
            apiResponse.setMessage("USER LIST LOADED FAILED");
            apiResponse.setStatus(HttpStatus.BAD_REQUEST.value());
            apiResponse.setData(null);
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<APIResponse<?>> updateUser(@PathVariable Long id, @RequestBody User userRequest) {

        APIResponse<Object> apiResponse = new APIResponse<>();

        Optional<User> optionalUser = userRegisterService.findById(id);

        if (optionalUser.isEmpty()) {
            apiResponse.setMessage("USER NOT FOUND");
            apiResponse.setStatus(HttpStatus.NOT_FOUND.value());
            apiResponse.setData(null);
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }

        User existingUser = optionalUser.get();

        User updatedUser = new User();
        updatedUser.setId(existingUser.getId());
        updatedUser.setAddress(userRequest.getAddress());
        updatedUser.setEmail(userRequest.getEmail());
        updatedUser.setFirstName(userRequest.getFirstName());
        updatedUser.setLastName(userRequest.getLastName());
        updatedUser.setPhone(userRequest.getPhone());
        updatedUser.setPassword(userRequest.getPassword());
        updatedUser.setCity(userRequest.getCity());
        updatedUser.setState(userRequest.getState());
        updatedUser.setZip(userRequest.getZip());
        updatedUser.setCountry(userRequest.getCountry());
        updatedUser.setUsername(userRequest.getUsername());


        User savedUser = userRegisterService.updateUser(updatedUser);

        apiResponse.setMessage("USER UPDATED SUCCESSFULLY");
        apiResponse.setStatus(HttpStatus.OK.value());
        apiResponse.setData(savedUser);

        return ResponseEntity.ok(apiResponse);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<APIResponse<?>> deleteUser(@PathVariable Long id) {

        APIResponse<Object> apiResponse = new APIResponse<>();

        Optional<User> user = userRegisterService.findById(id);

        if (user == null) {
            apiResponse.setMessage("USER NOT FOUND");
            apiResponse.setStatus(HttpStatus.NOT_FOUND.value());
            apiResponse.setData(null);
            return new ResponseEntity<>(apiResponse, HttpStatus.NOT_FOUND);
        }

       userRegisterService.deleteUser(id);

        apiResponse.setMessage("USER DELETED SUCCESSFULLY");
        apiResponse.setStatus(HttpStatus.OK.value());
        apiResponse.setData(null);

        return ResponseEntity.ok(apiResponse);
    }


}
