package com.app.ecom.controller;

import com.app.ecom.DTO.OrderResponse;
import com.app.ecom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/order")
    public ResponseEntity<Optional<OrderResponse>> createOrder(@RequestHeader ("X-UserId") Long userId){
        Optional<OrderResponse> orderResponse = orderService.createOrder(userId);
        return orderResponse.isPresent()?new ResponseEntity<>(orderResponse, HttpStatus.CREATED):
                new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

}
