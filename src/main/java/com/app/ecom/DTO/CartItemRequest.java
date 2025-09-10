package com.app.ecom.DTO;

import com.app.ecom.model.User;
import lombok.Data;

@Data
public class CartItemRequest {
    private Long ProductId;
    private int quantity;

    public static void deletebyUser(User user) {
    }
}
