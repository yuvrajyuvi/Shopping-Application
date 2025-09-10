package com.app.ecom.service;

import com.app.ecom.DTO.AddressDto;
import com.app.ecom.DTO.UserRequest;
import com.app.ecom.DTO.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    //public List<User> users = new ArrayList<>();

   // private Long id = 1L;

    public List<UserResponse> getUsers(){
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    private UserResponse  mapToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());

        if(user.getAddress()!=null){
            AddressDto addressDto = new AddressDto();
            addressDto.setStreet(user.getAddress().getStreet());
            addressDto.setCity(user.getAddress().getCity());
            addressDto.setState(user.getAddress().getState());
            addressDto.setCountry(user.getAddress().getCountry());
            addressDto.setZipcode(user.getAddress().getZipcode());
            response.setAddressDto(addressDto);
        }
        return response;
    }

    public String saveUser( UserRequest userRequest){
        User user = new User();
       user = updateUserRequestToUser(user,userRequest);
       // user.setUserId(id++);
        userRepository.save(user);

        return "saved successfully";
    }

    private User updateUserRequestToUser(User user,UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());

        if(userRequest.getAddressDto()!=null){
            Address address = new Address();
            address.setStreet(userRequest.getAddressDto().getStreet());
            address.setCity(userRequest.getAddressDto().getCity());
            address.setState(userRequest.getAddressDto().getState());
            address.setCountry(userRequest.getAddressDto().getCountry());
            address.setZipcode(userRequest.getAddressDto().getZipcode());
            user.setAddress(address);
        }
        return user;
    }

    public Optional<UserResponse> findById(Long id) {

//        for(User user:users){
//            if(user.getUserId().equals(id)){
//                return user;
//            }
//        }

        return userRepository.findById(id).map(this::mapToUserResponse);
//        Optional<User> user = users.stream().filter(usersList->usersList.getUserId().equals(id)).findFirst();
//        return user;

    }

    public Boolean updateUser(Long id, UserRequest userRequest) {
         return userRepository.findById(id)
                .map(user1->{updateUserRequestToUser(user1,userRequest);
                userRepository.save(user1);
                return true;}
                ).orElse(false);
    }
}
