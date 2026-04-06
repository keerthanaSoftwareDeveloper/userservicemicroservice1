package com.example.UserService.contoller;

import com.example.UserService.common.APIResponse;
import com.example.UserService.dto.OrderDTO;
import com.example.UserService.dto.ProductRequest;
import com.example.UserService.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }



    @PostMapping("/orderUser")
    public APIResponse<OrderDTO> forwardProduct(
            @RequestBody OrderDTO request) {

        APIResponse<OrderDTO> response =
                orderService.forwardOrder(request);

        return response;
    }







}
