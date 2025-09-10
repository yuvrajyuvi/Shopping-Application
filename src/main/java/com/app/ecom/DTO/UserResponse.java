package com.app.ecom.DTO;

import com.app.ecom.Enum.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role ;
    private AddressDto addressDto;
}
