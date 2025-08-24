package com.ecommerce.user.services;

import com.ecommerce.user.dtos.UserRequest;
import com.ecommerce.user.dtos.AddressDTO;
import com.ecommerce.user.dtos.UserResponse;
import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.User;
import com.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public List<UserResponse> fetchAllUsers()
    {
        return userRepository.findAll().stream().map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }
    public void addUser(UserRequest userRequest)
    {
        User user=new User();
        updateUserFromRequest(user,userRequest);
        userRepository.save(user);
    }


    public Optional<UserResponse> fetchUser(String id) {
        return userRepository.findById(id).map(this::mapToUserResponse);
    }

    public boolean updateUser(String id, UserRequest updatedUserRequest) {
        return userRepository.findById(id)
                .map(existingUser->{
                    updateUserFromRequest(existingUser,updatedUserRequest);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }
    private void updateUserFromRequest(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());
        if(userRequest.getAddress()!=null)
        {
            AddressDTO addressDTO=userRequest.getAddress();
            Address address=new Address();
            address.setCity(addressDTO.getCity());
            address.setCountry(addressDTO.getCountry());
            address.setState(addressDTO.getState());
            address.setStreet(addressDTO.getStreet());
            address.setZipcode(addressDTO.getZipcode());
            user.setAddress(address);
        }

    }
    private UserResponse mapToUserResponse(User user)
    {
        UserResponse userResponse=new UserResponse();
        userResponse.setId(String.valueOf(user.getId()));
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setPhone(user.getPhone());
        userResponse.setEmail(user.getEmail());
        userResponse.setUserRole(user.getUserRole());
        if(user.getAddress()!=null)
        {
            Address address=user.getAddress();
            AddressDTO addressDTO=new AddressDTO();
            addressDTO.setCity(address.getCity());
            addressDTO.setStreet(address.getStreet());
            addressDTO.setCountry(address.getCountry());
            addressDTO.setState(address.getState());
            addressDTO.setZipcode(address.getZipcode());
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }
}
