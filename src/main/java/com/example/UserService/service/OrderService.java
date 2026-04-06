package com.example.UserService.service;

import com.example.UserService.common.APIResponse;
import com.example.UserService.common.PaymentClient;
import com.example.UserService.common.UserClient;
import com.example.UserService.dto.OrderDTO;
import com.example.UserService.dto.Payment;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


@Service
public class OrderService {

    private final UserClient userClient;
    private final PaymentClient paymentClient;

    public OrderService(UserClient userClient,PaymentClient paymentClient) {
        this.paymentClient=paymentClient;
        this.userClient = userClient;
    }
    @CircuitBreaker(name = "productService", fallbackMethod = "productFallback")
    public APIResponse<OrderDTO> forwardOrder(OrderDTO request) {
        return userClient.forwardOrder(request);
    }




    public APIResponse<OrderDTO> productFallback(OrderDTO request,Throwable rex) {
        APIResponse<OrderDTO> response = new APIResponse<>();
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setMessage("SERVER ERROR, PLEASE TRY AGAIN LATER. ");
        response.setData(null);
        return response;
    }


    public APIResponse<Payment> backwardOrder(Payment payment) {
        Payment payment1=paymentClient.payment(payment);
        APIResponse<Payment> apiResponse = new APIResponse<>();
        apiResponse.setStatus(HttpStatus.ACCEPTED.value());
        apiResponse.setMessage("Data registered");
        apiResponse.setData(payment1);
        return apiResponse;

    }
}




