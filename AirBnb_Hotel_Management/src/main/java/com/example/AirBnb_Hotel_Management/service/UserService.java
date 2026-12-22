package com.example.AirBnb_Hotel_Management.service;

import com.example.AirBnb_Hotel_Management.dto.ProfileUpdateRequestDto;
import com.example.AirBnb_Hotel_Management.dto.UserDto;
import com.example.AirBnb_Hotel_Management.entity.User;

public interface UserService {
    User getUserById(Long Id);
    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
