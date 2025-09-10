package com.app.ecom.service;

import com.app.ecom.DTO.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.model.User;
import com.app.ecom.repository.CartItemRepository;
import com.app.ecom.repository.ProductRepository;
import com.app.ecom.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartItemService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CartItemRepository cartItemRepository;
    public Boolean addToCart(Long userId, CartItemRequest cartRequest) {
        Optional<Product> productOpt = productRepository.findById(cartRequest.getProductId());
        if(productOpt.isEmpty()){
            return false;
        }
        Product product = productOpt.get();
        if(product.getStockQuantity()<cartRequest.getQuantity()){
            return false;
        }
        Optional<User> userOpt = userRepository.findById(userId);
        if(userOpt.isEmpty()){
            return false;
        }
        User user = userOpt.get();
        CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user,product);
        if(existingCartItem!=null){
            existingCartItem.setQuantity(existingCartItem.getQuantity()+cartRequest.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        }
        else {
             CartItem cartItem = new CartItem();
             cartItem.setUser(user);
             cartItem.setProduct(product);
             cartItem.setQuantity(cartRequest.getQuantity());
             cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartRequest.getQuantity())));
             cartItemRepository.save(cartItem);

        }
        return true;
    }

    public Boolean deleteCart(Long userId, Long productId) {
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<User> userOpt = userRepository.findById(userId);
        if(productOpt.isPresent() & userOpt.isPresent()){
            cartItemRepository.deleteByUserAndProduct(userOpt.get(),productOpt.get());
            return true;
        }
        return false;
    }

    public List<CartItem> getCartItem(Long userId) {
     return userRepository.findById(userId)
             .map(user->cartItemRepository.findByUser(user))
             .orElseGet(List::of);
    }

    public void clearCart(Long userId) {

        userRepository.findById(userId).ifPresent(CartItemRequest::deletebyUser);
    }
}
