package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.entity.User;
import com.example.AirBnb_Hotel_Management.exception.ResourceNotFoundException;
import com.example.AirBnb_Hotel_Management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with this userid :" +id ));
    }
}
