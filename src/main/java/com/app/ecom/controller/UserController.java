package com.app.ecom.controller;

import com.app.ecom.DTO.UserRequest;
import com.app.ecom.DTO.UserResponse;
import com.app.ecom.service.UserService;
import com.app.ecom.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/user")
    public ResponseEntity<List<UserResponse>> getUsers(){
        List<UserResponse> userList = userService.getUsers();
        if (userList.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return  new ResponseEntity<List<UserResponse>>(userList,HttpStatus.OK);
    }

    @PostMapping("/user")
    public ResponseEntity<String> saveUser(@RequestBody UserRequest userRequest){
        String userStatus = userService.saveUser(userRequest);
        return new ResponseEntity<>(userStatus,HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<Optional<UserResponse>> getUserById(@PathVariable Long id){
        Optional<UserResponse> user = userService.findById(id);
        if(user .isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<Optional<UserResponse>>(user, HttpStatus.OK);
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id,
                                        @RequestBody UserRequest userRequest) {
        Boolean userToUpdate = userService.updateUser(id, userRequest);
        if (userToUpdate == false) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(userToUpdate, HttpStatus.OK);
        }
    }
}
