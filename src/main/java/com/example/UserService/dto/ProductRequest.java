package com.example.UserService.dto;

import lombok.Data;

@Data
public class ProductRequest {
    private Long productId;
    private Long customerId;
    private String customerName;
    private String productName;
    private String productDescription;
    private Double productPrice;
    private Integer productQuantity;
    private String customerAddress;
    private String customerPhone;
    private String customerEmail;
}
