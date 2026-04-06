package com.example.UserService.common;

import com.example.UserService.dto.Payment;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "paymentService",url = "http://localhost:9092")
public interface PaymentClient {
    @PostMapping("payment")
     Payment  payment(@RequestBody Payment payment);
}
