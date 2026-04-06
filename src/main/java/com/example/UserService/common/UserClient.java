package com.example.UserService.common;

import com.example.UserService.dto.OrderDTO;
import com.example.UserService.dto.Payment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@FeignClient(name = "product-service",url = "http://localhost:9091")
public interface UserClient {

    @PostMapping(value = "/product/save", consumes = "application/json")
    APIResponse<OrderDTO> forwardOrder(
            @RequestBody OrderDTO request);
}
