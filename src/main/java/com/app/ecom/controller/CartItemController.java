package com.app.ecom.controller;

import com.app.ecom.DTO.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.service.CartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class CartItemController {
    @Autowired
    private CartItemService cartItemService;

    @PostMapping("/cartItem")
    public ResponseEntity<String> addToCart(@RequestHeader ("X-UserId") Long userId,
                                            @RequestBody CartItemRequest cartRequest){
        Boolean message = cartItemService.addToCart(userId,cartRequest);
        return message?new ResponseEntity<>("cartUpdated", HttpStatus.CREATED):
                new ResponseEntity<>("cart or product or user is not found",HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/cartItem/{productId}")
    public ResponseEntity<Void> deleteCart(@RequestHeader ("X-UserId") Long userId,
                                           @PathVariable Long productId){
        Boolean delete = cartItemService.deleteCart(userId,productId);
        return delete?new ResponseEntity<>(HttpStatus.NO_CONTENT):new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/cartItem")
    public ResponseEntity<List<CartItem>> getCart(@RequestHeader ("X-UserId") Long userId){
        List<CartItem> carts = cartItemService.getCartItem(userId);
        return carts.isEmpty()?new ResponseEntity<>(HttpStatus.NOT_FOUND):new ResponseEntity<>(carts,HttpStatus.FOUND);
    }
}
